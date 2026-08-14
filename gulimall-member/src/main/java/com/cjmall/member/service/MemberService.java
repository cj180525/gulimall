package com.cjmall.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.member.entity.Member;

import java.util.Map;

/**
 * 会员
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface MemberService extends IService<Member> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
