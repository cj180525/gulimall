package com.cjmall.product.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.product.entity.AttrAttrgroupRelation;
import com.cjmall.product.service.AttrAttrgroupRelationService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 属性&属性分组关联
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("product/attrAttrgroupRelation")
public class AttrAttrgroupRelationController {
    @Resource
    private AttrAttrgroupRelationService attrAttrgroupRelationService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = attrAttrgroupRelationService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{attrAttrgroupRelationId}")
    public R info(@PathVariable("attrAttrgroupRelationId") Long attrAttrgroupRelationId){
        AttrAttrgroupRelation attrAttrgroupRelation = attrAttrgroupRelationService.getById(attrAttrgroupRelationId);
        return R.ok().put("attrAttrgroupRelation", attrAttrgroupRelation);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody AttrAttrgroupRelation attrAttrgroupRelation){
        attrAttrgroupRelationService.save(attrAttrgroupRelation);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody AttrAttrgroupRelation attrAttrgroupRelation){
        attrAttrgroupRelationService.updateById(attrAttrgroupRelation);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] attrAttrgroupRelationIds){
        attrAttrgroupRelationService.removeByIds(Arrays.asList(attrAttrgroupRelationIds));
        return R.ok();
    }

}