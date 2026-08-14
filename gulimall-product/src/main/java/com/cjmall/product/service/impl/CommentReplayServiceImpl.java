package com.cjmall.product.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.product.entity.CommentReplay;
import com.cjmall.product.mapper.CommentReplayMapper;
import com.cjmall.product.service.CommentReplayService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 商品评价回复关系
 *
 * @author cj180
 * @since 2024-04-09
 */
@Service
public class CommentReplayServiceImpl extends ServiceImpl<CommentReplayMapper, CommentReplay> implements CommentReplayService {

    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        IPage<CommentReplay> page = this.page(
                new Query<CommentReplay>().getPage(params),
                new QueryWrapper<CommentReplay>()
        );
        return new PageUtil(page);
    }

}
