package com.cjmall.order.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.order.entity.OrderOperateHistory;
import com.cjmall.order.service.OrderOperateHistoryService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 订单操作历史记录
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("order/orderOperateHistory")
public class OrderOperateHistoryController {
    @Resource
    private OrderOperateHistoryService orderOperateHistoryService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = orderOperateHistoryService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{orderOperateHistoryId}")
    public R info(@PathVariable("orderOperateHistoryId") Long orderOperateHistoryId){
        OrderOperateHistory orderOperateHistory = orderOperateHistoryService.getById(orderOperateHistoryId);
        return R.ok().put("orderOperateHistory", orderOperateHistory);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody OrderOperateHistory orderOperateHistory){
        orderOperateHistoryService.save(orderOperateHistory);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody OrderOperateHistory orderOperateHistory){
        orderOperateHistoryService.updateById(orderOperateHistory);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] orderOperateHistoryIds){
        orderOperateHistoryService.removeByIds(Arrays.asList(orderOperateHistoryIds));
        return R.ok();
    }

}