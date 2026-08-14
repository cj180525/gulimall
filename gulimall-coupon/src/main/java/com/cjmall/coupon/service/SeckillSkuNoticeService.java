package com.cjmall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.coupon.entity.SeckillSkuNotice;

import java.util.Map;

/**
 * 秒杀商品通知订阅
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface SeckillSkuNoticeService extends IService<SeckillSkuNotice> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
