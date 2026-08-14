package com.cjmall.product.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.product.entity.CategoryBrandRelation;
import com.cjmall.product.service.CategoryBrandRelationService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 品牌分类关联
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("product/categoryBrandRelation")
public class CategoryBrandRelationController {
    @Resource
    private CategoryBrandRelationService categoryBrandRelationService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = categoryBrandRelationService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{categoryBrandRelationId}")
    public R info(@PathVariable("categoryBrandRelationId") Long categoryBrandRelationId){
        CategoryBrandRelation categoryBrandRelation = categoryBrandRelationService.getById(categoryBrandRelationId);
        return R.ok().put("categoryBrandRelation", categoryBrandRelation);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CategoryBrandRelation categoryBrandRelation){
        categoryBrandRelationService.save(categoryBrandRelation);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody CategoryBrandRelation categoryBrandRelation){
        categoryBrandRelationService.updateById(categoryBrandRelation);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] categoryBrandRelationIds){
        categoryBrandRelationService.removeByIds(Arrays.asList(categoryBrandRelationIds));
        return R.ok();
    }

}