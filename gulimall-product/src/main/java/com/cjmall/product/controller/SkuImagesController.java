package com.cjmall.product.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.product.entity.SkuImages;
import com.cjmall.product.service.SkuImagesService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * sku图片
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("product/skuImages")
public class SkuImagesController {
    @Resource
    private SkuImagesService skuImagesService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = skuImagesService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{skuImagesId}")
    public R info(@PathVariable("skuImagesId") Long skuImagesId){
        SkuImages skuImages = skuImagesService.getById(skuImagesId);
        return R.ok().put("skuImages", skuImages);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SkuImages skuImages){
        skuImagesService.save(skuImages);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody SkuImages skuImages){
        skuImagesService.updateById(skuImages);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] skuImagesIds){
        skuImagesService.removeByIds(Arrays.asList(skuImagesIds));
        return R.ok();
    }

}