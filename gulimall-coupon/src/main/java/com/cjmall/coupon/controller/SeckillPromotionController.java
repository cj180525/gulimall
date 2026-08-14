package com.cjmall.coupon.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.coupon.entity.SeckillPromotion;
import com.cjmall.coupon.service.SeckillPromotionService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 秒杀活动
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("coupon/seckillPromotion")
public class SeckillPromotionController {
    @Resource
    private SeckillPromotionService seckillPromotionService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = seckillPromotionService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{seckillPromotionId}")
    public R info(@PathVariable("seckillPromotionId") Long seckillPromotionId){
        SeckillPromotion seckillPromotion = seckillPromotionService.getById(seckillPromotionId);
        return R.ok().put("seckillPromotion", seckillPromotion);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SeckillPromotion seckillPromotion){
        seckillPromotionService.save(seckillPromotion);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody SeckillPromotion seckillPromotion){
        seckillPromotionService.updateById(seckillPromotion);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] seckillPromotionIds){
        seckillPromotionService.removeByIds(Arrays.asList(seckillPromotionIds));
        return R.ok();
    }

}