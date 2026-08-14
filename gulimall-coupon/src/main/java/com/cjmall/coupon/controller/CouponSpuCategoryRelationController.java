package com.cjmall.coupon.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.coupon.entity.CouponSpuCategoryRelation;
import com.cjmall.coupon.service.CouponSpuCategoryRelationService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 优惠券分类关联
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("coupon/couponSpuCategoryRelation")
public class CouponSpuCategoryRelationController {
    @Resource
    private CouponSpuCategoryRelationService couponSpuCategoryRelationService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = couponSpuCategoryRelationService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{couponSpuCategoryRelationId}")
    public R info(@PathVariable("couponSpuCategoryRelationId") Long couponSpuCategoryRelationId){
        CouponSpuCategoryRelation couponSpuCategoryRelation = couponSpuCategoryRelationService.getById(couponSpuCategoryRelationId);
        return R.ok().put("couponSpuCategoryRelation", couponSpuCategoryRelation);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CouponSpuCategoryRelation couponSpuCategoryRelation){
        couponSpuCategoryRelationService.save(couponSpuCategoryRelation);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody CouponSpuCategoryRelation couponSpuCategoryRelation){
        couponSpuCategoryRelationService.updateById(couponSpuCategoryRelation);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] couponSpuCategoryRelationIds){
        couponSpuCategoryRelationService.removeByIds(Arrays.asList(couponSpuCategoryRelationIds));
        return R.ok();
    }

}