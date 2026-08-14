package com.cjmall.order.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.order.entity.OrderReturnApply;
import com.cjmall.order.service.OrderReturnApplyService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 订单退货申请
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("order/orderReturnApply")
public class OrderReturnApplyController {
    @Resource
    private OrderReturnApplyService orderReturnApplyService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = orderReturnApplyService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{orderReturnApplyId}")
    public R info(@PathVariable("orderReturnApplyId") Long orderReturnApplyId){
        OrderReturnApply orderReturnApply = orderReturnApplyService.getById(orderReturnApplyId);
        return R.ok().put("orderReturnApply", orderReturnApply);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody OrderReturnApply orderReturnApply){
        orderReturnApplyService.save(orderReturnApply);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody OrderReturnApply orderReturnApply){
        orderReturnApplyService.updateById(orderReturnApply);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] orderReturnApplyIds){
        orderReturnApplyService.removeByIds(Arrays.asList(orderReturnApplyIds));
        return R.ok();
    }

}