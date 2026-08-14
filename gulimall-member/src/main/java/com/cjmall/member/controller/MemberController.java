package com.cjmall.member.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.member.entity.Member;
import com.cjmall.member.feign.CouponFeignService;
import com.cjmall.member.service.MemberService;
import jakarta.annotation.Resource;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 会员
 *
 * @author cj180
 * @since 2024-04-09
 */
@RefreshScope
@RestController
@RequestMapping("member/member")
public class MemberController {
    @Resource
    private MemberService memberService;

    @Resource
    CouponFeignService couponFeignService;

    @RequestMapping("/coupons")
    public R test(){
        Member member = new Member();
        member.setNickname("cj180");

        R memberCoupons = couponFeignService.memberCoupons();
        return R.ok().put("member", member).put("coupons", memberCoupons.get("coupon"));
    }

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = memberService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{memberId}")
    public R info(@PathVariable("memberId") Long memberId){
        Member member = memberService.getById(memberId);
        return R.ok().put("member", member);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody Member member){
        memberService.save(member);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody Member member){
        memberService.updateById(member);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] memberIds){
        memberService.removeByIds(Arrays.asList(memberIds));
        return R.ok();
    }

}