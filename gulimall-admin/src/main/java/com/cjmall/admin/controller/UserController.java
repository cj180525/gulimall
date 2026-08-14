package com.cjmall.admin.controller;

import com.cjmall.admin.entity.User;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.R;
import com.cjmall.admin.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 系统用户
 *
 * @author cj180
 * @since 2024-05-13
 */
@RestController
@RequestMapping("admin/user")
public class UserController {
    @Resource
    private UserService userService;

    /**
     * 跳过姓名或邮箱查找用户
     */
    @GetMapping("/findUserByNameOrEmail/{text}")
    public R findUserByNameOrEmail(@PathVariable("text")  String text){
        User user = userService.findUserByNameOrEmail(text);
        return R.ok().put("user", user);
    }

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtil page = userService.queryPage(params);
        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{userId}")
    public R info(@PathVariable("userId") Long userId){
        User user = userService.getById(userId);
        return R.ok().put("user", user);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody User user){
        userService.save(user);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody User user){
        userService.updateById(user);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] userIds){
        userService.removeByIds(Arrays.asList(userIds));
        return R.ok();
    }

}