package com.cjmall.product.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.product.entity.SkuSaleAttrValue;
import com.cjmall.product.service.SkuSaleAttrValueService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * sku销售属性&值
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("product/skuSaleAttrValue")
public class SkuSaleAttrValueController {
    @Resource
    private SkuSaleAttrValueService skuSaleAttrValueService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = skuSaleAttrValueService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{skuSaleAttrValueId}")
    public R info(@PathVariable("skuSaleAttrValueId") Long skuSaleAttrValueId){
        SkuSaleAttrValue skuSaleAttrValue = skuSaleAttrValueService.getById(skuSaleAttrValueId);
        return R.ok().put("skuSaleAttrValue", skuSaleAttrValue);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SkuSaleAttrValue skuSaleAttrValue){
        skuSaleAttrValueService.save(skuSaleAttrValue);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody SkuSaleAttrValue skuSaleAttrValue){
        skuSaleAttrValueService.updateById(skuSaleAttrValue);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] skuSaleAttrValueIds){
        skuSaleAttrValueService.removeByIds(Arrays.asList(skuSaleAttrValueIds));
        return R.ok();
    }

}