package com.cjmall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.coupon.entity.SkuLadder;

import java.util.Map;

/**
 * 商品阶梯价格
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface SkuLadderService extends IService<SkuLadder> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
