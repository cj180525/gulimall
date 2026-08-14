package com.cjmall.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.order.entity.OrderReturnReason;

import java.util.Map;

/**
 * 退货原因
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface OrderReturnReasonService extends IService<OrderReturnReason> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
