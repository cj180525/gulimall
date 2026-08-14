package com.cjmall.gateway.handler;

import com.cjmall.commonutils.rest.R;
import com.cjmall.gateway.mapper.UserMapper;
import com.cjmall.gateway.service.impl.SecurityUserDetails;
import com.cjmall.gateway.utils.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.Resource;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.server.WebFilterExchange;
import org.springframework.security.web.server.authentication.WebFilterChainServerAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author cj180
 * @description 登录接口执行器
 * @date 2024年5月20日 14:26
 */
@Slf4j
@Component
public class AuthenticationSuccessHandler extends WebFilterChainServerAuthenticationSuccessHandler {

    @Resource
    private UserMapper userMapper;

    @Resource
    private JwtUtil jwtUtil;

    @SneakyThrows
    @Override
    public Mono<Void> onAuthenticationSuccess(WebFilterExchange webFilterExchange, Authentication authentication) {
        ServerWebExchange exchange = webFilterExchange.getExchange();
        ServerHttpResponse response = exchange.getResponse();
        // 设置headers
        HttpHeaders httpHeaders = response.getHeaders();
        httpHeaders.add("Content-Type", "application/json; charset=UTF-8");
        // 设置body
        SecurityUserDetails user = (SecurityUserDetails) authentication.getPrincipal();
        String token = jwtUtil.creatJwt(user.getUserId().toString(), user.getUsername(), user.getRole());
        ObjectMapper mapper = new ObjectMapper();
        DataBuffer dataBuffer = response.bufferFactory().wrap(mapper.writeValueAsBytes(R.ok().put("token", token)));
        return response.writeWith(Mono.just(dataBuffer));
    }

}