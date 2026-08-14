package com.cjmall.member.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.member.entity.MemberCollectSubject;
import com.cjmall.member.service.MemberCollectSubjectService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 会员收藏的专题活动
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("member/memberCollectSubject")
public class MemberCollectSubjectController {
    @Resource
    private MemberCollectSubjectService memberCollectSubjectService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = memberCollectSubjectService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{memberCollectSubjectId}")
    public R info(@PathVariable("memberCollectSubjectId") Long memberCollectSubjectId){
        MemberCollectSubject memberCollectSubject = memberCollectSubjectService.getById(memberCollectSubjectId);
        return R.ok().put("memberCollectSubject", memberCollectSubject);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MemberCollectSubject memberCollectSubject){
        memberCollectSubjectService.save(memberCollectSubject);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody MemberCollectSubject memberCollectSubject){
        memberCollectSubjectService.updateById(memberCollectSubject);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] memberCollectSubjectIds){
        memberCollectSubjectService.removeByIds(Arrays.asList(memberCollectSubjectIds));
        return R.ok();
    }

}