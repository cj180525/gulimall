package com.cjmall.product.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.product.entity.SpuInfo;
import com.cjmall.product.mapper.SpuInfoMapper;
import com.cjmall.product.service.SpuInfoService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * spu信息
 *
 * @author cj180
 * @since 2024-04-09
 */
@Service
public class SpuInfoServiceImpl extends ServiceImpl<SpuInfoMapper, SpuInfo> implements SpuInfoService {

    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        IPage<SpuInfo> page = this.page(
                new Query<SpuInfo>().getPage(params),
                new QueryWrapper<SpuInfo>()
        );
        return new PageUtil(page);
    }

}
