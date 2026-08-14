package com.cjmall.member.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.member.entity.MemberLevel;
import com.cjmall.member.service.MemberLevelService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 会员等级
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("member/memberLevel")
public class MemberLevelController {
    @Resource
    private MemberLevelService memberLevelService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = memberLevelService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{memberLevelId}")
    public R info(@PathVariable("memberLevelId") Long memberLevelId){
        MemberLevel memberLevel = memberLevelService.getById(memberLevelId);
        return R.ok().put("memberLevel", memberLevel);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MemberLevel memberLevel){
        memberLevelService.save(memberLevel);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody MemberLevel memberLevel){
        memberLevelService.updateById(memberLevel);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] memberLevelIds){
        memberLevelService.removeByIds(Arrays.asList(memberLevelIds));
        return R.ok();
    }

}