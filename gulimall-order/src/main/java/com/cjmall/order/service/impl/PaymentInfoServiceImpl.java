package com.cjmall.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.order.entity.PaymentInfo;
import com.cjmall.order.mapper.PaymentInfoMapper;
import com.cjmall.order.service.PaymentInfoService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 支付信息表
 *
 * @author cj180
 * @since 2024-04-09
 */
@Service
public class PaymentInfoServiceImpl extends ServiceImpl<PaymentInfoMapper, PaymentInfo> implements PaymentInfoService {

    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        IPage<PaymentInfo> page = this.page(
                new Query<PaymentInfo>().getPage(params),
                new QueryWrapper<PaymentInfo>()
        );
        return new PageUtil(page);
    }

}
