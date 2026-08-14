package com.cjmall.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.order.entity.PaymentInfo;

import java.util.Map;

/**
 * 支付信息表
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface PaymentInfoService extends IService<PaymentInfo> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
