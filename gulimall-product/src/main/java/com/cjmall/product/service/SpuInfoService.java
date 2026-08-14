package com.cjmall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.product.entity.SpuInfo;

import java.util.Map;

/**
 * spu信息
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface SpuInfoService extends IService<SpuInfo> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
