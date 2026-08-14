package com.cjmall.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.order.entity.Order;
import com.cjmall.order.mapper.OrderMapper;
import com.cjmall.order.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 订单
 *
 * @author cj180
 * @since 2024-04-09
 */
@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        IPage<Order> page = this.page(
                new Query<Order>().getPage(params),
                new QueryWrapper<Order>()
        );
        return new PageUtil(page);
    }

}
