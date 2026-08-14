package com.cjmall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.coupon.entity.CouponSpuCategoryRelation;

import java.util.Map;

/**
 * 优惠券分类关联
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface CouponSpuCategoryRelationService extends IService<CouponSpuCategoryRelation> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
