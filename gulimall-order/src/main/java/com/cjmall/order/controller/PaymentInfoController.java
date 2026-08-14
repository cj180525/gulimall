package com.cjmall.order.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.order.entity.PaymentInfo;
import com.cjmall.order.service.PaymentInfoService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 支付信息表
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("order/paymentInfo")
public class PaymentInfoController {
    @Resource
    private PaymentInfoService paymentInfoService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = paymentInfoService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{paymentInfoId}")
    public R info(@PathVariable("paymentInfoId") Long paymentInfoId){
        PaymentInfo paymentInfo = paymentInfoService.getById(paymentInfoId);
        return R.ok().put("paymentInfo", paymentInfo);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody PaymentInfo paymentInfo){
        paymentInfoService.save(paymentInfo);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody PaymentInfo paymentInfo){
        paymentInfoService.updateById(paymentInfo);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] paymentInfoIds){
        paymentInfoService.removeByIds(Arrays.asList(paymentInfoIds));
        return R.ok();
    }

}