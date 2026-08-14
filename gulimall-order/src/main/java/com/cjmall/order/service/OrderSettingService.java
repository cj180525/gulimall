package com.cjmall.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.order.entity.OrderSetting;

import java.util.Map;

/**
 * 订单配置信息
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface OrderSettingService extends IService<OrderSetting> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
