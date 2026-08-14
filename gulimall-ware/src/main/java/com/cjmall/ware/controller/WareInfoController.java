package com.cjmall.ware.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.ware.entity.WareInfo;
import com.cjmall.ware.service.WareInfoService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 仓库信息
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("ware/wareInfo")
public class WareInfoController {
    @Resource
    private WareInfoService wareInfoService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = wareInfoService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{wareInfoId}")
    public R info(@PathVariable("wareInfoId") Long wareInfoId){
        WareInfo wareInfo = wareInfoService.getById(wareInfoId);
        return R.ok().put("wareInfo", wareInfo);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody WareInfo wareInfo){
        wareInfoService.save(wareInfo);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody WareInfo wareInfo){
        wareInfoService.updateById(wareInfo);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] wareInfoIds){
        wareInfoService.removeByIds(Arrays.asList(wareInfoIds));
        return R.ok();
    }

}