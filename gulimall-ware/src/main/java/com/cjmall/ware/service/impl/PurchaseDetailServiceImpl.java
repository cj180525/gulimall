package com.cjmall.ware.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.ware.entity.PurchaseDetail;
import com.cjmall.ware.mapper.PurchaseDetailMapper;
import com.cjmall.ware.service.PurchaseDetailService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 
 *
 * @author cj180
 * @since 2024-04-09
 */
@Service
public class PurchaseDetailServiceImpl extends ServiceImpl<PurchaseDetailMapper, PurchaseDetail> implements PurchaseDetailService {

    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        IPage<PurchaseDetail> page = this.page(
                new Query<PurchaseDetail>().getPage(params),
                new QueryWrapper<PurchaseDetail>()
        );
        return new PageUtil(page);
    }

}
