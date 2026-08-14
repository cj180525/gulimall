package com.cjmall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.coupon.entity.MemberPrice;

import java.util.Map;

/**
 * 商品会员价格
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface MemberPriceService extends IService<MemberPrice> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
