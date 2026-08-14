package com.cjmall.product.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.product.entity.CommentReplay;
import com.cjmall.product.service.CommentReplayService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 商品评价回复关系
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("product/commentReplay")
public class CommentReplayController {
    @Resource
    private CommentReplayService commentReplayService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = commentReplayService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{commentReplayId}")
    public R info(@PathVariable("commentReplayId") Long commentReplayId){
        CommentReplay commentReplay = commentReplayService.getById(commentReplayId);
        return R.ok().put("commentReplay", commentReplay);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CommentReplay commentReplay){
        commentReplayService.save(commentReplay);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody CommentReplay commentReplay){
        commentReplayService.updateById(commentReplay);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] commentReplayIds){
        commentReplayService.removeByIds(Arrays.asList(commentReplayIds));
        return R.ok();
    }

}