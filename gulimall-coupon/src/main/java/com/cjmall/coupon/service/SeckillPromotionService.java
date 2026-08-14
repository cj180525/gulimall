package com.cjmall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.coupon.entity.SeckillPromotion;

import java.util.Map;

/**
 * 秒杀活动
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface SeckillPromotionService extends IService<SeckillPromotion> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
