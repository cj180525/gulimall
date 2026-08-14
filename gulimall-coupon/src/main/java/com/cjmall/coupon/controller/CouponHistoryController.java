package com.cjmall.coupon.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.coupon.entity.CouponHistory;
import com.cjmall.coupon.service.CouponHistoryService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 优惠券领取历史记录
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("coupon/couponHistory")
public class CouponHistoryController {
    @Resource
    private CouponHistoryService couponHistoryService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = couponHistoryService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{couponHistoryId}")
    public R info(@PathVariable("couponHistoryId") Long couponHistoryId){
        CouponHistory couponHistory = couponHistoryService.getById(couponHistoryId);
        return R.ok().put("couponHistory", couponHistory);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CouponHistory couponHistory){
        couponHistoryService.save(couponHistory);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody CouponHistory couponHistory){
        couponHistoryService.updateById(couponHistory);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] couponHistoryIds){
        couponHistoryService.removeByIds(Arrays.asList(couponHistoryIds));
        return R.ok();
    }

}