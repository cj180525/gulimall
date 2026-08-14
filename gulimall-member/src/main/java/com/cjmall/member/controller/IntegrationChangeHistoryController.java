package com.cjmall.member.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.member.entity.IntegrationChangeHistory;
import com.cjmall.member.service.IntegrationChangeHistoryService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 积分变化历史记录
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("member/integrationChangeHistory")
public class IntegrationChangeHistoryController {
    @Resource
    private IntegrationChangeHistoryService integrationChangeHistoryService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = integrationChangeHistoryService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{integrationChangeHistoryId}")
    public R info(@PathVariable("integrationChangeHistoryId") Long integrationChangeHistoryId){
        IntegrationChangeHistory integrationChangeHistory = integrationChangeHistoryService.getById(integrationChangeHistoryId);
        return R.ok().put("integrationChangeHistory", integrationChangeHistory);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody IntegrationChangeHistory integrationChangeHistory){
        integrationChangeHistoryService.save(integrationChangeHistory);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody IntegrationChangeHistory integrationChangeHistory){
        integrationChangeHistoryService.updateById(integrationChangeHistory);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] integrationChangeHistoryIds){
        integrationChangeHistoryService.removeByIds(Arrays.asList(integrationChangeHistoryIds));
        return R.ok();
    }

}