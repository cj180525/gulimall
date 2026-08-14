package com.cjmall.gateway.service.impl;

import com.cjmall.gateway.entity.UserDTO;
import com.cjmall.gateway.mapper.UserMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.Collection;

/**
 * @description 用户默认实现
 * @author cj180
 * @date 2024年5月21日 13:51
 */
@Slf4j
@Component("SecurityUserDetailsImpl")
public class SecurityUserDetailsImpl implements ReactiveUserDetailsService {

    @Resource
    private UserMapper userMapper;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public Mono<UserDetails> findByUsername(String username) {
        UserDTO user = userMapper.selectUserAndRoleByUsername(username);
        log.info("调用数据库根据用户名获取用户:" + user);
        if (user == null) {
            throw new UsernameNotFoundException("用户名或密码错误!!!");
        } else {
            Collection<GrantedAuthority> authorities = new ArrayList<>();
            if (StringUtils.isNotEmpty(user.getRole())) {
                authorities.add(new SimpleGrantedAuthority(user.getRole()));
            } else {
                throw new UsernameNotFoundException("用户权限异常!!!");
            }
            SecurityUserDetails securityUserDetails = new SecurityUserDetails(user.getUsername(),
                    "{bcrypt}" + user.getPassword(), authorities, user.getUserId(), user.getRole());
            return Mono.just(securityUserDetails);
        }
    }

}
