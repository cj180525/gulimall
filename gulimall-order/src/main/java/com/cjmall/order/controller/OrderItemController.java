package com.cjmall.order.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.order.entity.OrderItem;
import com.cjmall.order.service.OrderItemService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 订单项信息
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("order/orderItem")
public class OrderItemController {
    @Resource
    private OrderItemService orderItemService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = orderItemService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{orderItemId}")
    public R info(@PathVariable("orderItemId") Long orderItemId){
        OrderItem orderItem = orderItemService.getById(orderItemId);
        return R.ok().put("orderItem", orderItem);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody OrderItem orderItem){
        orderItemService.save(orderItem);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody OrderItem orderItem){
        orderItemService.updateById(orderItem);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] orderItemIds){
        orderItemService.removeByIds(Arrays.asList(orderItemIds));
        return R.ok();
    }

}