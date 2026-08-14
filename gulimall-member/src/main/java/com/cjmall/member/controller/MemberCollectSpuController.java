package com.cjmall.member.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.member.entity.MemberCollectSpu;
import com.cjmall.member.service.MemberCollectSpuService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 会员收藏的商品
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("member/memberCollectSpu")
public class MemberCollectSpuController {
    @Resource
    private MemberCollectSpuService memberCollectSpuService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = memberCollectSpuService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{memberCollectSpuId}")
    public R info(@PathVariable("memberCollectSpuId") Long memberCollectSpuId){
        MemberCollectSpu memberCollectSpu = memberCollectSpuService.getById(memberCollectSpuId);
        return R.ok().put("memberCollectSpu", memberCollectSpu);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MemberCollectSpu memberCollectSpu){
        memberCollectSpuService.save(memberCollectSpu);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody MemberCollectSpu memberCollectSpu){
        memberCollectSpuService.updateById(memberCollectSpu);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] memberCollectSpuIds){
        memberCollectSpuService.removeByIds(Arrays.asList(memberCollectSpuIds));
        return R.ok();
    }

}