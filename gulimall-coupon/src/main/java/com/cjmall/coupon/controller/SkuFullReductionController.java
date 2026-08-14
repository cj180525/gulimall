package com.cjmall.coupon.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.coupon.entity.SkuFullReduction;
import com.cjmall.coupon.service.SkuFullReductionService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 商品满减信息
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("coupon/skuFullReduction")
public class SkuFullReductionController {
    @Resource
    private SkuFullReductionService skuFullReductionService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = skuFullReductionService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{skuFullReductionId}")
    public R info(@PathVariable("skuFullReductionId") Long skuFullReductionId){
        SkuFullReduction skuFullReduction = skuFullReductionService.getById(skuFullReductionId);
        return R.ok().put("skuFullReduction", skuFullReduction);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SkuFullReduction skuFullReduction){
        skuFullReductionService.save(skuFullReduction);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody SkuFullReduction skuFullReduction){
        skuFullReductionService.updateById(skuFullReduction);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] skuFullReductionIds){
        skuFullReductionService.removeByIds(Arrays.asList(skuFullReductionIds));
        return R.ok();
    }

}