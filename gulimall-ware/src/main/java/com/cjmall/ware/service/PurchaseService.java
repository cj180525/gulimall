package com.cjmall.ware.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.ware.entity.Purchase;

import java.util.Map;

/**
 * 采购信息
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface PurchaseService extends IService<Purchase> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
