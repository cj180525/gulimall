package com.cjmall.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.order.entity.OrderReturnApply;

import java.util.Map;

/**
 * 订单退货申请
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface OrderReturnApplyService extends IService<OrderReturnApply> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
