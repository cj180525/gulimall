package com.cjmall.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.member.entity.MemberCollectSubject;

import java.util.Map;

/**
 * 会员收藏的专题活动
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface MemberCollectSubjectService extends IService<MemberCollectSubject> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
