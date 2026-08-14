package com.cjmall.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.member.entity.MemberLevel;

import java.util.Map;

/**
 * 会员等级
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface MemberLevelService extends IService<MemberLevel> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
