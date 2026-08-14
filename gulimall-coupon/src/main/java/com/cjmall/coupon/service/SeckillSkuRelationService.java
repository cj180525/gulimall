package com.cjmall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.coupon.entity.SeckillSkuRelation;

import java.util.Map;

/**
 * 秒杀活动商品关联
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface SeckillSkuRelationService extends IService<SeckillSkuRelation> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
