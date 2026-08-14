package com.cjmall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.coupon.entity.CouponSpuRelation;

import java.util.Map;

/**
 * 优惠券与产品关联
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface CouponSpuRelationService extends IService<CouponSpuRelation> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
