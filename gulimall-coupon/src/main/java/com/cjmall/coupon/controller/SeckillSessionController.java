package com.cjmall.coupon.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.coupon.entity.SeckillSession;
import com.cjmall.coupon.service.SeckillSessionService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 秒杀活动场次
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("coupon/seckillSession")
public class SeckillSessionController {
    @Resource
    private SeckillSessionService seckillSessionService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = seckillSessionService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{seckillSessionId}")
    public R info(@PathVariable("seckillSessionId") Long seckillSessionId){
        SeckillSession seckillSession = seckillSessionService.getById(seckillSessionId);
        return R.ok().put("seckillSession", seckillSession);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SeckillSession seckillSession){
        seckillSessionService.save(seckillSession);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody SeckillSession seckillSession){
        seckillSessionService.updateById(seckillSession);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] seckillSessionIds){
        seckillSessionService.removeByIds(Arrays.asList(seckillSessionIds));
        return R.ok();
    }

}