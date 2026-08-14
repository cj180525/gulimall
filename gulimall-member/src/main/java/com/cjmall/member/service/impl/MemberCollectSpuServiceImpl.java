package com.cjmall.member.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.member.entity.MemberCollectSpu;
import com.cjmall.member.mapper.MemberCollectSpuMapper;
import com.cjmall.member.service.MemberCollectSpuService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 会员收藏的商品
 *
 * @author cj180
 * @since 2024-04-09
 */
@Service
public class MemberCollectSpuServiceImpl extends ServiceImpl<MemberCollectSpuMapper, MemberCollectSpu> implements MemberCollectSpuService {

    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        IPage<MemberCollectSpu> page = this.page(
                new Query<MemberCollectSpu>().getPage(params),
                new QueryWrapper<MemberCollectSpu>()
        );
        return new PageUtil(page);
    }

}
