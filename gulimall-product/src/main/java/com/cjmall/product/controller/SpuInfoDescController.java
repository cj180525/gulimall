package com.cjmall.product.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.product.entity.SpuInfoDesc;
import com.cjmall.product.service.SpuInfoDescService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * spu信息介绍
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("product/spuInfoDesc")
public class SpuInfoDescController {
    @Resource
    private SpuInfoDescService spuInfoDescService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = spuInfoDescService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{spuInfoDescId}")
    public R info(@PathVariable("spuInfoDescId") Long spuInfoDescId){
        SpuInfoDesc spuInfoDesc = spuInfoDescService.getById(spuInfoDescId);
        return R.ok().put("spuInfoDesc", spuInfoDesc);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SpuInfoDesc spuInfoDesc){
        spuInfoDescService.save(spuInfoDesc);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody SpuInfoDesc spuInfoDesc){
        spuInfoDescService.updateById(spuInfoDesc);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] spuInfoDescIds){
        spuInfoDescService.removeByIds(Arrays.asList(spuInfoDescIds));
        return R.ok();
    }

}