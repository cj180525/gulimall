package com.cjmall.coupon.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.coupon.entity.SeckillSkuRelation;
import com.cjmall.coupon.service.SeckillSkuRelationService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 秒杀活动商品关联
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("coupon/seckillSkuRelation")
public class SeckillSkuRelationController {
    @Resource
    private SeckillSkuRelationService seckillSkuRelationService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = seckillSkuRelationService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{seckillSkuRelationId}")
    public R info(@PathVariable("seckillSkuRelationId") Long seckillSkuRelationId){
        SeckillSkuRelation seckillSkuRelation = seckillSkuRelationService.getById(seckillSkuRelationId);
        return R.ok().put("seckillSkuRelation", seckillSkuRelation);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SeckillSkuRelation seckillSkuRelation){
        seckillSkuRelationService.save(seckillSkuRelation);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody SeckillSkuRelation seckillSkuRelation){
        seckillSkuRelationService.updateById(seckillSkuRelation);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] seckillSkuRelationIds){
        seckillSkuRelationService.removeByIds(Arrays.asList(seckillSkuRelationIds));
        return R.ok();
    }

}