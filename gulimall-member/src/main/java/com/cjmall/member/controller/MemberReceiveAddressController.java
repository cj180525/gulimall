package com.cjmall.member.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.member.entity.MemberReceiveAddress;
import com.cjmall.member.service.MemberReceiveAddressService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 会员收货地址
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("member/memberReceiveAddress")
public class MemberReceiveAddressController {
    @Resource
    private MemberReceiveAddressService memberReceiveAddressService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = memberReceiveAddressService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{memberReceiveAddressId}")
    public R info(@PathVariable("memberReceiveAddressId") Long memberReceiveAddressId){
        MemberReceiveAddress memberReceiveAddress = memberReceiveAddressService.getById(memberReceiveAddressId);
        return R.ok().put("memberReceiveAddress", memberReceiveAddress);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MemberReceiveAddress memberReceiveAddress){
        memberReceiveAddressService.save(memberReceiveAddress);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody MemberReceiveAddress memberReceiveAddress){
        memberReceiveAddressService.updateById(memberReceiveAddress);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] memberReceiveAddressIds){
        memberReceiveAddressService.removeByIds(Arrays.asList(memberReceiveAddressIds));
        return R.ok();
    }

}