package com.cjmall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.coupon.entity.HomeSubjectSpu;

import java.util.Map;

/**
 * 专题商品
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface HomeSubjectSpuService extends IService<HomeSubjectSpu> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
