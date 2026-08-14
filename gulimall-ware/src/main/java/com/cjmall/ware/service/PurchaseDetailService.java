package com.cjmall.ware.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.ware.entity.PurchaseDetail;

import java.util.Map;

/**
 * 
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface PurchaseDetailService extends IService<PurchaseDetail> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
