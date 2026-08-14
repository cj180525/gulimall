package com.cjmall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.product.entity.AttrGroup;

import java.util.Map;

/**
 * 属性分组
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface AttrGroupService extends IService<AttrGroup> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

    /**
     * 分页查询 根据ID
     */
    PageUtil queryPage(Map<String, Object> params, Long attrGroupId);

}
