package com.cjmall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.product.entity.SpuComment;

import java.util.Map;

/**
 * 商品评价
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface SpuCommentService extends IService<SpuComment> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
