package com.cjmall.member.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.member.entity.MemberStatisticsInfo;
import com.cjmall.member.service.MemberStatisticsInfoService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 会员统计信息
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("member/memberStatisticsInfo")
public class MemberStatisticsInfoController {
    @Resource
    private MemberStatisticsInfoService memberStatisticsInfoService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = memberStatisticsInfoService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{memberStatisticsInfoId}")
    public R info(@PathVariable("memberStatisticsInfoId") Long memberStatisticsInfoId){
        MemberStatisticsInfo memberStatisticsInfo = memberStatisticsInfoService.getById(memberStatisticsInfoId);
        return R.ok().put("memberStatisticsInfo", memberStatisticsInfo);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MemberStatisticsInfo memberStatisticsInfo){
        memberStatisticsInfoService.save(memberStatisticsInfo);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody MemberStatisticsInfo memberStatisticsInfo){
        memberStatisticsInfoService.updateById(memberStatisticsInfo);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] memberStatisticsInfoIds){
        memberStatisticsInfoService.removeByIds(Arrays.asList(memberStatisticsInfoIds));
        return R.ok();
    }

}