package com.cjmall.coupon.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.coupon.entity.MemberPrice;
import com.cjmall.coupon.service.MemberPriceService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 商品会员价格
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("coupon/memberPrice")
public class MemberPriceController {
    @Resource
    private MemberPriceService memberPriceService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = memberPriceService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{memberPriceId}")
    public R info(@PathVariable("memberPriceId") Long memberPriceId){
        MemberPrice memberPrice = memberPriceService.getById(memberPriceId);
        return R.ok().put("memberPrice", memberPrice);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MemberPrice memberPrice){
        memberPriceService.save(memberPrice);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody MemberPrice memberPrice){
        memberPriceService.updateById(memberPrice);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] memberPriceIds){
        memberPriceService.removeByIds(Arrays.asList(memberPriceIds));
        return R.ok();
    }

}