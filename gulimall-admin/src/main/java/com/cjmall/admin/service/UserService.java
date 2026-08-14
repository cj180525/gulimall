package com.cjmall.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.admin.entity.User;
import com.cjmall.commonutils.utils.PageUtil;

import java.util.Map;

/**
 * 系统用户
 *
 * @author cj180
 * @since 2024-05-13
 */
public interface UserService extends IService<User> {

    /**
     * 分页查询
     */
    User findUserByNameOrEmail(String text);

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
