package com.cjmall.product.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.product.entity.SkuImages;
import com.cjmall.product.mapper.SkuImagesMapper;
import com.cjmall.product.service.SkuImagesService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * sku图片
 *
 * @author cj180
 * @since 2024-04-09
 */
@Service
public class SkuImagesServiceImpl extends ServiceImpl<SkuImagesMapper, SkuImages> implements SkuImagesService {

    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        IPage<SkuImages> page = this.page(
                new Query<SkuImages>().getPage(params),
                new QueryWrapper<SkuImages>()
        );
        return new PageUtil(page);
    }

}
