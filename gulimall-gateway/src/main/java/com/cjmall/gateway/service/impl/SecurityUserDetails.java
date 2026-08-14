package com.cjmall.gateway.service.impl;

import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.io.Serializable;
import java.util.Collection;

/**
 * @description 用户默认实现
 * @author cj180
 * @date 2024年5月21日 13:51
 */
@Getter
public class SecurityUserDetails extends User implements Serializable {

    private final Long userId;

    private final String role;

    public SecurityUserDetails(String username, String password, Collection<? extends GrantedAuthority> authorities,
                               Long userId, String role) {
        super(username, password, authorities);
        this.userId = userId;
        this.role = role;
    }

}
