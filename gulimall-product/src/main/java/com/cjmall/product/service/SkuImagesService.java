package com.cjmall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.product.entity.SkuImages;

import java.util.Map;

/**
 * sku图片
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface SkuImagesService extends IService<SkuImages> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
