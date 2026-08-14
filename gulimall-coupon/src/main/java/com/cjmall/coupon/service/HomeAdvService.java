package com.cjmall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.coupon.entity.HomeAdv;

import java.util.Map;

/**
 * 首页轮播广告
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface HomeAdvService extends IService<HomeAdv> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
