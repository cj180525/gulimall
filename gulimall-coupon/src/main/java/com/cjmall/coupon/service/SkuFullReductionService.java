package com.cjmall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.coupon.entity.SkuFullReduction;

import java.util.Map;

/**
 * 商品满减信息
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface SkuFullReductionService extends IService<SkuFullReduction> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
