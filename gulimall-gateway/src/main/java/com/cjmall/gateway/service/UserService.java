package com.cjmall.gateway.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.gateway.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;

/**
 * 系统用户
 *
 * @author cj180
 * @since 2024-05-13
 */
public interface UserService extends IService<User> {

    User findUserByNameOrEmail(String text);

}
