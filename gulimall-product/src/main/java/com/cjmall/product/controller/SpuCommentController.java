package com.cjmall.product.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.product.entity.SpuComment;
import com.cjmall.product.service.SpuCommentService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 商品评价
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("product/spuComment")
public class SpuCommentController {
    @Resource
    private SpuCommentService spuCommentService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = spuCommentService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{spuCommentId}")
    public R info(@PathVariable("spuCommentId") Long spuCommentId){
        SpuComment spuComment = spuCommentService.getById(spuCommentId);
        return R.ok().put("spuComment", spuComment);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SpuComment spuComment){
        spuCommentService.save(spuComment);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody SpuComment spuComment){
        spuCommentService.updateById(spuComment);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] spuCommentIds){
        spuCommentService.removeByIds(Arrays.asList(spuCommentIds));
        return R.ok();
    }

}