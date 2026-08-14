package com.cjmall.coupon.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.coupon.entity.SpuBounds;
import com.cjmall.coupon.service.SpuBoundsService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 商品spu积分设置
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("coupon/spuBounds")
public class SpuBoundsController {
    @Resource
    private SpuBoundsService spuBoundsService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = spuBoundsService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{spuBoundsId}")
    public R info(@PathVariable("spuBoundsId") Long spuBoundsId){
        SpuBounds spuBounds = spuBoundsService.getById(spuBoundsId);
        return R.ok().put("spuBounds", spuBounds);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SpuBounds spuBounds){
        spuBoundsService.save(spuBounds);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody SpuBounds spuBounds){
        spuBoundsService.updateById(spuBounds);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] spuBoundsIds){
        spuBoundsService.removeByIds(Arrays.asList(spuBoundsIds));
        return R.ok();
    }

}