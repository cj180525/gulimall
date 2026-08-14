package com.cjmall.product.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.product.entity.AttrGroup;
import com.cjmall.product.service.AttrGroupService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 属性分组
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("product/attrGroup")
public class AttrGroupController {
    @Resource
    private AttrGroupService attrGroupService;

    /**
     * 列表
     */
    @RequestMapping("/list/{attrGroupId}")
    public R list(@RequestParam Map<String, Object> params, @PathVariable("attrGroupId") Long attrGroupId){
//        PageUtil page = attrGroupService.queryPage(params);
        PageUtil page = attrGroupService.queryPage(params, attrGroupId);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{attrGroupId}")
    public R info(@PathVariable("attrGroupId") Long attrGroupId){
        AttrGroup attrGroup = attrGroupService.getById(attrGroupId);
        return R.ok().put("attrGroup", attrGroup);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody AttrGroup attrGroup){
        attrGroupService.save(attrGroup);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody AttrGroup attrGroup){
        attrGroupService.updateById(attrGroup);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] attrGroupIds){
        attrGroupService.removeByIds(Arrays.asList(attrGroupIds));
        return R.ok();
    }

}