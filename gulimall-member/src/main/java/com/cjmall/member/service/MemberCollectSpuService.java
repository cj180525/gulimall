package com.cjmall.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.member.entity.MemberCollectSpu;

import java.util.Map;

/**
 * 会员收藏的商品
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface MemberCollectSpuService extends IService<MemberCollectSpu> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
