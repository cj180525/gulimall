package com.cjmall.product.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.product.entity.SkuSaleAttrValue;
import com.cjmall.product.mapper.SkuSaleAttrValueMapper;
import com.cjmall.product.service.SkuSaleAttrValueService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * sku销售属性&值
 *
 * @author cj180
 * @since 2024-04-09
 */
@Service
public class SkuSaleAttrValueServiceImpl extends ServiceImpl<SkuSaleAttrValueMapper, SkuSaleAttrValue> implements SkuSaleAttrValueService {

    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        IPage<SkuSaleAttrValue> page = this.page(
                new Query<SkuSaleAttrValue>().getPage(params),
                new QueryWrapper<SkuSaleAttrValue>()
        );
        return new PageUtil(page);
    }

}
