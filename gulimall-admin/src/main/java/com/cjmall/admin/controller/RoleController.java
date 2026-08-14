package com.cjmall.admin.controller;

import com.cjmall.admin.entity.Role;
import com.cjmall.admin.service.RoleService;
import com.cjmall.commonutils.rest.R;
import com.cjmall.commonutils.utils.PageUtil;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 角色
 *
 * @author cj180
 * @since 2024-05-14
 */
@RestController
@RequestMapping("admin/role")
public class RoleController {
    @Resource
    private RoleService roleService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = roleService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{roleId}")
    public R info(@PathVariable("roleId") Long roleId){
        Role role = roleService.getById(roleId);
        return R.ok().put("role", role);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody Role role){
        roleService.save(role);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody Role role){
        roleService.updateById(role);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] roleIds){
        roleService.removeByIds(Arrays.asList(roleIds));
        return R.ok();
    }

}