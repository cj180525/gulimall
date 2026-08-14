package com.cjmall.ware.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.ware.entity.WareSku;

import java.util.Map;

/**
 * 商品库存
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface WareSkuService extends IService<WareSku> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
