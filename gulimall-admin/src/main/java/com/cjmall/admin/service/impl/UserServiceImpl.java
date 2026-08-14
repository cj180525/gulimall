package com.cjmall.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.admin.entity.User;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.admin.mapper.UserMapper;
import com.cjmall.admin.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 系统用户
 *
 * @author cj180
 * @since 2024-05-13
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        User user = this.findUserByNameOrEmail(username);
//        if (user == null) {
//            throw new UsernameNotFoundException("用户名或密码错误!!");
//        }
//        return org.springframework.security.core.userdetails.User.withUsername(username)
//                .password(user.getPassword())
//                .roles("admin")
//                .build();
//    }

    @Override
    public User findUserByNameOrEmail(String text) {
        return this.query()
                .eq("username", text)
                .or().eq("email", text)
                .one();
    }

    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        IPage<User> page = this.page(
                new Query<User>().getPage(params),
                new QueryWrapper<User>()
        );
        return new PageUtil(page);
    }

}
