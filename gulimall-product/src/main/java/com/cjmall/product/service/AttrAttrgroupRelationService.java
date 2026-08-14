package com.cjmall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.product.entity.AttrAttrgroupRelation;

import java.util.Map;

/**
 * 属性&属性分组关联
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface AttrAttrgroupRelationService extends IService<AttrAttrgroupRelation> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
