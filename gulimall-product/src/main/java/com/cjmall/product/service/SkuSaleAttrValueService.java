package com.cjmall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.product.entity.SkuSaleAttrValue;

import java.util.Map;

/**
 * sku销售属性&值
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface SkuSaleAttrValueService extends IService<SkuSaleAttrValue> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
