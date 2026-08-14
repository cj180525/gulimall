package com.cjmall.coupon.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.coupon.entity.HomeSubject;
import com.cjmall.coupon.mapper.HomeSubjectMapper;
import com.cjmall.coupon.service.HomeSubjectService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 首页专题表【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
 *
 * @author cj180
 * @since 2024-04-09
 */
@Service
public class HomeSubjectServiceImpl extends ServiceImpl<HomeSubjectMapper, HomeSubject> implements HomeSubjectService {

    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        IPage<HomeSubject> page = this.page(
                new Query<HomeSubject>().getPage(params),
                new QueryWrapper<HomeSubject>()
        );
        return new PageUtil(page);
    }

}
