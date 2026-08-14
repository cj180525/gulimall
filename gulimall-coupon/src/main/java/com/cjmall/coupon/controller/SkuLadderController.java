package com.cjmall.coupon.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.coupon.entity.SkuLadder;
import com.cjmall.coupon.service.SkuLadderService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 商品阶梯价格
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("coupon/skuLadder")
public class SkuLadderController {
    @Resource
    private SkuLadderService skuLadderService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = skuLadderService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{skuLadderId}")
    public R info(@PathVariable("skuLadderId") Long skuLadderId){
        SkuLadder skuLadder = skuLadderService.getById(skuLadderId);
        return R.ok().put("skuLadder", skuLadder);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SkuLadder skuLadder){
        skuLadderService.save(skuLadder);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody SkuLadder skuLadder){
        skuLadderService.updateById(skuLadder);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] skuLadderIds){
        skuLadderService.removeByIds(Arrays.asList(skuLadderIds));
        return R.ok();
    }

}