package com.cjmall.order.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.order.entity.RefundInfo;
import com.cjmall.order.service.RefundInfoService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 退款信息
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("order/refundInfo")
public class RefundInfoController {
    @Resource
    private RefundInfoService refundInfoService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = refundInfoService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{refundInfoId}")
    public R info(@PathVariable("refundInfoId") Long refundInfoId){
        RefundInfo refundInfo = refundInfoService.getById(refundInfoId);
        return R.ok().put("refundInfo", refundInfo);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody RefundInfo refundInfo){
        refundInfoService.save(refundInfo);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody RefundInfo refundInfo){
        refundInfoService.updateById(refundInfo);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] refundInfoIds){
        refundInfoService.removeByIds(Arrays.asList(refundInfoIds));
        return R.ok();
    }

}