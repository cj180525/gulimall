package com.cjmall.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.order.entity.Order;

import java.util.Map;

/**
 * 订单
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface OrderService extends IService<Order> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
