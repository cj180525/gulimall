package com.cjmall.admin.controller;

import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.admin.entity.UserRole;
import com.cjmall.admin.service.UserRoleService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 用户与角色对应关系
 *
 * @author cj180
 * @since 2024-05-14
 */
@RestController
@RequestMapping("admin/userRole")
public class UserRoleController {
    @Resource
    private UserRoleService userRoleService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = userRoleService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{userRoleId}")
    public R info(@PathVariable("userRoleId") Long userRoleId){
        UserRole userRole = userRoleService.getById(userRoleId);
        return R.ok().put("userRole", userRole);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody UserRole userRole){
        userRoleService.save(userRole);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody UserRole userRole){
        userRoleService.updateById(userRole);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] userRoleIds){
        userRoleService.removeByIds(Arrays.asList(userRoleIds));
        return R.ok();
    }

}