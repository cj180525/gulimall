package com.cjmall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.coupon.entity.CouponHistory;

import java.util.Map;

/**
 * 优惠券领取历史记录
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface CouponHistoryService extends IService<CouponHistory> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
