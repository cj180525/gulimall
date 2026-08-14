package com.cjmall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.product.entity.Brand;

import java.util.Map;

/**
 * 品牌
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface BrandService extends IService<Brand> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
