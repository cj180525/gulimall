package com.cjmall.ware.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.ware.entity.WareOrderTask;
import com.cjmall.ware.service.WareOrderTaskService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 库存工作单
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("ware/wareOrderTask")
public class WareOrderTaskController {
    @Resource
    private WareOrderTaskService wareOrderTaskService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = wareOrderTaskService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{wareOrderTaskId}")
    public R info(@PathVariable("wareOrderTaskId") Long wareOrderTaskId){
        WareOrderTask wareOrderTask = wareOrderTaskService.getById(wareOrderTaskId);
        return R.ok().put("wareOrderTask", wareOrderTask);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody WareOrderTask wareOrderTask){
        wareOrderTaskService.save(wareOrderTask);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody WareOrderTask wareOrderTask){
        wareOrderTaskService.updateById(wareOrderTask);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] wareOrderTaskIds){
        wareOrderTaskService.removeByIds(Arrays.asList(wareOrderTaskIds));
        return R.ok();
    }

}