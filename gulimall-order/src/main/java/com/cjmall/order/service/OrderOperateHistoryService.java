package com.cjmall.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.order.entity.OrderOperateHistory;

import java.util.Map;

/**
 * 订单操作历史记录
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface OrderOperateHistoryService extends IService<OrderOperateHistory> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
