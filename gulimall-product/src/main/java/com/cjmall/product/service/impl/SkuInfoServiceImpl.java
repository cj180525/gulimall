package com.cjmall.product.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.product.entity.SkuInfo;
import com.cjmall.product.mapper.SkuInfoMapper;
import com.cjmall.product.service.SkuInfoService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * sku信息
 *
 * @author cj180
 * @since 2024-04-09
 */
@Service
public class SkuInfoServiceImpl extends ServiceImpl<SkuInfoMapper, SkuInfo> implements SkuInfoService {

    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        IPage<SkuInfo> page = this.page(
                new Query<SkuInfo>().getPage(params),
                new QueryWrapper<SkuInfo>()
        );
        return new PageUtil(page);
    }

}
