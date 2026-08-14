package com.cjmall.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.member.entity.MemberStatisticsInfo;

import java.util.Map;

/**
 * 会员统计信息
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface MemberStatisticsInfoService extends IService<MemberStatisticsInfo> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
