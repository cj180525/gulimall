package com.cjmall.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.member.entity.IntegrationChangeHistory;

import java.util.Map;

/**
 * 积分变化历史记录
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface IntegrationChangeHistoryService extends IService<IntegrationChangeHistory> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
