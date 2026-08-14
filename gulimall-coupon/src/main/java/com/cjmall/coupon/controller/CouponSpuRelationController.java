package com.cjmall.coupon.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.coupon.entity.CouponSpuRelation;
import com.cjmall.coupon.service.CouponSpuRelationService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 优惠券与产品关联
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("coupon/couponSpuRelation")
public class CouponSpuRelationController {
    @Resource
    private CouponSpuRelationService couponSpuRelationService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = couponSpuRelationService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{couponSpuRelationId}")
    public R info(@PathVariable("couponSpuRelationId") Long couponSpuRelationId){
        CouponSpuRelation couponSpuRelation = couponSpuRelationService.getById(couponSpuRelationId);
        return R.ok().put("couponSpuRelation", couponSpuRelation);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CouponSpuRelation couponSpuRelation){
        couponSpuRelationService.save(couponSpuRelation);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody CouponSpuRelation couponSpuRelation){
        couponSpuRelationService.updateById(couponSpuRelation);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] couponSpuRelationIds){
        couponSpuRelationService.removeByIds(Arrays.asList(couponSpuRelationIds));
        return R.ok();
    }

}