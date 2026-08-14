package com.cjmall.product.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.product.entity.Brand;
import com.cjmall.product.mapper.BrandMapper;
import com.cjmall.product.service.BrandService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 品牌
 *
 * @author cj180
 * @since 2024-04-09
 */
@Service
public class BrandServiceImpl extends ServiceImpl<BrandMapper, Brand> implements BrandService {

    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        String name = (String) params.get("name");
        String descript = (String) params.get("descript");
        String firstLetter = (String) params.get("firstLetter");
        IPage<Brand> page = this.page(
                new Query<Brand>().getPage(params),
                new QueryWrapper<Brand>().like("name",name)
                        .like("descript",descript)
                        .likeRight("first_letter",firstLetter)
        );
        return new PageUtil(page);
    }

}
