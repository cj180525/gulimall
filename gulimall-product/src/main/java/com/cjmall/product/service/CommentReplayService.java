package com.cjmall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.product.entity.CommentReplay;

import java.util.Map;

/**
 * 商品评价回复关系
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface CommentReplayService extends IService<CommentReplay> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
