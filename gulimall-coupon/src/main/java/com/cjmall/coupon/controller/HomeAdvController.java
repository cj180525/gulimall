package com.cjmall.coupon.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.coupon.entity.HomeAdv;
import com.cjmall.coupon.service.HomeAdvService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 首页轮播广告
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("coupon/homeAdv")
public class HomeAdvController {
    @Resource
    private HomeAdvService homeAdvService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = homeAdvService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{homeAdvId}")
    public R info(@PathVariable("homeAdvId") Long homeAdvId){
        HomeAdv homeAdv = homeAdvService.getById(homeAdvId);
        return R.ok().put("homeAdv", homeAdv);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody HomeAdv homeAdv){
        homeAdvService.save(homeAdv);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody HomeAdv homeAdv){
        homeAdvService.updateById(homeAdv);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] homeAdvIds){
        homeAdvService.removeByIds(Arrays.asList(homeAdvIds));
        return R.ok();
    }

}