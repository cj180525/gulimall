package com.cjmall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.coupon.entity.SpuBounds;

import java.util.Map;

/**
 * 商品spu积分设置
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface SpuBoundsService extends IService<SpuBounds> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
