package com.cjmall.coupon.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.coupon.entity.Coupon;
import com.cjmall.coupon.service.CouponService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * 优惠券信息
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("coupon/coupon")
public class CouponController {
    @Resource
    private CouponService couponService;

    @RequestMapping("/member/list")
    public R memberCoupons(){
        Coupon coupon = new Coupon();
        coupon.setCouponName("满100减10");
        return R.ok().put("coupon", List.of(coupon));
    }

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = couponService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{couponId}")
    public R info(@PathVariable("couponId") Long couponId){
        Coupon coupon = couponService.getById(couponId);
        return R.ok().put("coupon", coupon);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody Coupon coupon){
        couponService.save(coupon);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody Coupon coupon){
        couponService.updateById(coupon);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] couponIds){
        couponService.removeByIds(Arrays.asList(couponIds));
        return R.ok();
    }

}