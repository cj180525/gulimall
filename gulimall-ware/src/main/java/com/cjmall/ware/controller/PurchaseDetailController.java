package com.cjmall.ware.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.ware.entity.PurchaseDetail;
import com.cjmall.ware.service.PurchaseDetailService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("ware/purchaseDetail")
public class PurchaseDetailController {
    @Resource
    private PurchaseDetailService purchaseDetailService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = purchaseDetailService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{purchaseDetailId}")
    public R info(@PathVariable("purchaseDetailId") Long purchaseDetailId){
        PurchaseDetail purchaseDetail = purchaseDetailService.getById(purchaseDetailId);
        return R.ok().put("purchaseDetail", purchaseDetail);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody PurchaseDetail purchaseDetail){
        purchaseDetailService.save(purchaseDetail);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody PurchaseDetail purchaseDetail){
        purchaseDetailService.updateById(purchaseDetail);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] purchaseDetailIds){
        purchaseDetailService.removeByIds(Arrays.asList(purchaseDetailIds));
        return R.ok();
    }

}