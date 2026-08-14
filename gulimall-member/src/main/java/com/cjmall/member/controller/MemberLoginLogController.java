package com.cjmall.member.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.member.entity.MemberLoginLog;
import com.cjmall.member.service.MemberLoginLogService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 会员登录记录
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("member/memberLoginLog")
public class MemberLoginLogController {
    @Resource
    private MemberLoginLogService memberLoginLogService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = memberLoginLogService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{memberLoginLogId}")
    public R info(@PathVariable("memberLoginLogId") Long memberLoginLogId){
        MemberLoginLog memberLoginLog = memberLoginLogService.getById(memberLoginLogId);
        return R.ok().put("memberLoginLog", memberLoginLog);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MemberLoginLog memberLoginLog){
        memberLoginLogService.save(memberLoginLog);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody MemberLoginLog memberLoginLog){
        memberLoginLogService.updateById(memberLoginLog);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] memberLoginLogIds){
        memberLoginLogService.removeByIds(Arrays.asList(memberLoginLogIds));
        return R.ok();
    }

}