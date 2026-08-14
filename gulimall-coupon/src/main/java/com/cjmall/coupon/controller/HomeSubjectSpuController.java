package com.cjmall.coupon.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.coupon.entity.HomeSubjectSpu;
import com.cjmall.coupon.service.HomeSubjectSpuService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 专题商品
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("coupon/homeSubjectSpu")
public class HomeSubjectSpuController {
    @Resource
    private HomeSubjectSpuService homeSubjectSpuService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = homeSubjectSpuService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{homeSubjectSpuId}")
    public R info(@PathVariable("homeSubjectSpuId") Long homeSubjectSpuId){
        HomeSubjectSpu homeSubjectSpu = homeSubjectSpuService.getById(homeSubjectSpuId);
        return R.ok().put("homeSubjectSpu", homeSubjectSpu);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody HomeSubjectSpu homeSubjectSpu){
        homeSubjectSpuService.save(homeSubjectSpu);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody HomeSubjectSpu homeSubjectSpu){
        homeSubjectSpuService.updateById(homeSubjectSpu);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] homeSubjectSpuIds){
        homeSubjectSpuService.removeByIds(Arrays.asList(homeSubjectSpuIds));
        return R.ok();
    }

}