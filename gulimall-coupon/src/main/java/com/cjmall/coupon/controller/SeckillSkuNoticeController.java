package com.cjmall.coupon.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.coupon.entity.SeckillSkuNotice;
import com.cjmall.coupon.service.SeckillSkuNoticeService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 秒杀商品通知订阅
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("coupon/seckillSkuNotice")
public class SeckillSkuNoticeController {
    @Resource
    private SeckillSkuNoticeService seckillSkuNoticeService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = seckillSkuNoticeService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{seckillSkuNoticeId}")
    public R info(@PathVariable("seckillSkuNoticeId") Long seckillSkuNoticeId){
        SeckillSkuNotice seckillSkuNotice = seckillSkuNoticeService.getById(seckillSkuNoticeId);
        return R.ok().put("seckillSkuNotice", seckillSkuNotice);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SeckillSkuNotice seckillSkuNotice){
        seckillSkuNoticeService.save(seckillSkuNotice);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody SeckillSkuNotice seckillSkuNotice){
        seckillSkuNoticeService.updateById(seckillSkuNotice);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] seckillSkuNoticeIds){
        seckillSkuNoticeService.removeByIds(Arrays.asList(seckillSkuNoticeIds));
        return R.ok();
    }

}