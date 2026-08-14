package com.cjmall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.product.entity.Attr;

import java.util.Map;

/**
 * 商品属性
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface AttrService extends IService<Attr> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
