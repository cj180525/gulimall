package com.cjmall.product.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.product.entity.Attr;
import com.cjmall.product.service.AttrService;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/**
 * 商品属性
 *
 * @author cj180
 * @since 2024-04-09
 */
@RestController
@RequestMapping("product/attr")
public class AttrController {
    @Resource
    private AttrService attrService;

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    @GetMapping("/saveRedis")
    public R save(){
        redisTemplate.opsForValue().set("key1", "value1");
        return R.ok().put("value", Objects.requireNonNull(redisTemplate.opsForValue().get("key1")).toString());
    }

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = attrService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{attrId}")
    public R info(@PathVariable("attrId") Long attrId){
        Attr attr = attrService.getById(attrId);
        return R.ok().put("attr", attr);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody Attr attr){
        attrService.save(attr);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody Attr attr){
        attrService.updateById(attr);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] attrIds){
        attrService.removeByIds(Arrays.asList(attrIds));
        return R.ok();
    }

}