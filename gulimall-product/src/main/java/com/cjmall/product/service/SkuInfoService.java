package com.cjmall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.product.entity.SkuInfo;

import java.util.Map;

/**
 * sku信息
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface SkuInfoService extends IService<SkuInfo> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
