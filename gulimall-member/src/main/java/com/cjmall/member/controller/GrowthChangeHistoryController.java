package com.cjmall.member.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.member.entity.GrowthChangeHistory;
import com.cjmall.member.service.GrowthChangeHistoryService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 成长值变化历史记录
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("member/growthChangeHistory")
public class GrowthChangeHistoryController {
    @Resource
    private GrowthChangeHistoryService growthChangeHistoryService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = growthChangeHistoryService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{growthChangeHistoryId}")
    public R info(@PathVariable("growthChangeHistoryId") Long growthChangeHistoryId){
        GrowthChangeHistory growthChangeHistory = growthChangeHistoryService.getById(growthChangeHistoryId);
        return R.ok().put("growthChangeHistory", growthChangeHistory);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody GrowthChangeHistory growthChangeHistory){
        growthChangeHistoryService.save(growthChangeHistory);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody GrowthChangeHistory growthChangeHistory){
        growthChangeHistoryService.updateById(growthChangeHistory);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] growthChangeHistoryIds){
        growthChangeHistoryService.removeByIds(Arrays.asList(growthChangeHistoryIds));
        return R.ok();
    }

}