package com.cjmall.coupon.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.coupon.entity.HomeSubject;
import com.cjmall.coupon.service.HomeSubjectService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 首页专题表【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("coupon/homeSubject")
public class HomeSubjectController {
    @Resource
    private HomeSubjectService homeSubjectService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = homeSubjectService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{homeSubjectId}")
    public R info(@PathVariable("homeSubjectId") Long homeSubjectId){
        HomeSubject homeSubject = homeSubjectService.getById(homeSubjectId);
        return R.ok().put("homeSubject", homeSubject);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody HomeSubject homeSubject){
        homeSubjectService.save(homeSubject);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody HomeSubject homeSubject){
        homeSubjectService.updateById(homeSubject);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] homeSubjectIds){
        homeSubjectService.removeByIds(Arrays.asList(homeSubjectIds));
        return R.ok();
    }

}