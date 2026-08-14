package com.cjmall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.coupon.entity.SeckillSession;

import java.util.Map;

/**
 * 秒杀活动场次
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface SeckillSessionService extends IService<SeckillSession> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
