package com.cjmall.order.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.order.entity.OrderSetting;
import com.cjmall.order.service.OrderSettingService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 订单配置信息
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("order/orderSetting")
public class OrderSettingController {
    @Resource
    private OrderSettingService orderSettingService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = orderSettingService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{orderSettingId}")
    public R info(@PathVariable("orderSettingId") Long orderSettingId){
        OrderSetting orderSetting = orderSettingService.getById(orderSettingId);
        return R.ok().put("orderSetting", orderSetting);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody OrderSetting orderSetting){
        orderSettingService.save(orderSetting);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody OrderSetting orderSetting){
        orderSettingService.updateById(orderSetting);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] orderSettingIds){
        orderSettingService.removeByIds(Arrays.asList(orderSettingIds));
        return R.ok();
    }

}