package com.cjmall.product.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.product.entity.SpuInfo;
import com.cjmall.product.service.SpuInfoService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * spu信息
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("product/spuInfo")
public class SpuInfoController {
    @Resource
    private SpuInfoService spuInfoService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = spuInfoService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{spuInfoId}")
    public R info(@PathVariable("spuInfoId") Long spuInfoId){
        SpuInfo spuInfo = spuInfoService.getById(spuInfoId);
        return R.ok().put("spuInfo", spuInfo);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SpuInfo spuInfo){
        spuInfoService.save(spuInfo);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody SpuInfo spuInfo){
        spuInfoService.updateById(spuInfo);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] spuInfoIds){
        spuInfoService.removeByIds(Arrays.asList(spuInfoIds));
        return R.ok();
    }

}