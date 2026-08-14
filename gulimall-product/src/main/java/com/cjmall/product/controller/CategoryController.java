package com.cjmall.product.controller;

import com.cjmall.commonutils.rest.R;
import com.cjmall.product.entity.Category;
import com.cjmall.product.service.CategoryService;
import com.cjmall.product.vo.CategoryVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

/**
 * 商品三级分类
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("product/category")
public class CategoryController {
    @Resource
    private CategoryService categoryService;

    /**
     * 查询所有分类级子分类，以树形组装起来
     */
    @RequestMapping("/list/tree")
    public R list(){
        List<CategoryVO> entities = categoryService.listWithTree();
        return R.ok().put("data", entities);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{categoryId}")
    public R info(@PathVariable("categoryId") Long categoryId){
        Category category = categoryService.getById(categoryId);
        return R.ok().put("category", category);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody Category category){
        categoryService.save(category);
        return R.ok();
    }

    /**
     * 批量修改
     */
    @RequestMapping("/update/sort")
    public R updateSort(@RequestBody Category[] category){
        categoryService.updateBatchById(Arrays.asList(category));
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody Category category){
        categoryService.updateById(category);
        return R.ok();
    }

    /**
     * 删除
     * 参数中@RequestBody:获取请求体，必须发送POST请求
     * SpringMVC自动将请求体的数据(json)转换为对象
     */
    @RequestMapping("/delete")
    //@RequiresPermissions("product:category:delete")
    public R delete(@RequestBody Long[] catIds){
        //1、检查当前删除的菜单，是否被别的地方引用
        categoryService.removeByIds(Arrays.asList(catIds));
//        categoryService.removeMenuByIds(Arrays.asList(catIds));
        return R.ok();
    }

}