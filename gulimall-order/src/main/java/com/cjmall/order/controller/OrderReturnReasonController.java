package com.cjmall.order.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.order.entity.OrderReturnReason;
import com.cjmall.order.service.OrderReturnReasonService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 退货原因
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("order/orderReturnReason")
public class OrderReturnReasonController {
    @Resource
    private OrderReturnReasonService orderReturnReasonService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = orderReturnReasonService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{orderReturnReasonId}")
    public R info(@PathVariable("orderReturnReasonId") Long orderReturnReasonId){
        OrderReturnReason orderReturnReason = orderReturnReasonService.getById(orderReturnReasonId);
        return R.ok().put("orderReturnReason", orderReturnReason);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody OrderReturnReason orderReturnReason){
        orderReturnReasonService.save(orderReturnReason);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody OrderReturnReason orderReturnReason){
        orderReturnReasonService.updateById(orderReturnReason);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] orderReturnReasonIds){
        orderReturnReasonService.removeByIds(Arrays.asList(orderReturnReasonIds));
        return R.ok();
    }

}