package com.cjmall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.coupon.entity.HomeSubject;

import java.util.Map;

/**
 * 首页专题表【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface HomeSubjectService extends IService<HomeSubject> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
