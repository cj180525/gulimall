package com.cjmall.product.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.product.entity.ProductAttrValue;
import com.cjmall.product.service.ProductAttrValueService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * spu属性值
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("product/productAttrValue")
public class ProductAttrValueController {
    @Resource
    private ProductAttrValueService productAttrValueService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = productAttrValueService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{productAttrValueId}")
    public R info(@PathVariable("productAttrValueId") Long productAttrValueId){
        ProductAttrValue productAttrValue = productAttrValueService.getById(productAttrValueId);
        return R.ok().put("productAttrValue", productAttrValue);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ProductAttrValue productAttrValue){
        productAttrValueService.save(productAttrValue);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody ProductAttrValue productAttrValue){
        productAttrValueService.updateById(productAttrValue);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] productAttrValueIds){
        productAttrValueService.removeByIds(Arrays.asList(productAttrValueIds));
        return R.ok();
    }

}