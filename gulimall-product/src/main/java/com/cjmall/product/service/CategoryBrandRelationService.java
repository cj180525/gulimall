package com.cjmall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.product.entity.CategoryBrandRelation;

import java.util.Map;

/**
 * 品牌分类关联
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface CategoryBrandRelationService extends IService<CategoryBrandRelation> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
