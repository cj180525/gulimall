package com.cjmall.gateway.handler;

import com.cjmall.commonutils.constant.ResponseCode;
import com.cjmall.commonutils.rest.R;
import com.cjmall.gateway.utils.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.Resource;
import lombok.SneakyThrows;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.server.WebFilterExchange;
import org.springframework.security.web.server.authentication.logout.ServerLogoutSuccessHandler;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

/**
 * @author cj180
 * @description TODO
 * @date 2024年5月20日 14:26
 */
@Component
public class LogoutSuccessHandler implements ServerLogoutSuccessHandler {

    @Resource
    private JwtUtil jwtUtil;

    @SneakyThrows
    @Override
    public Mono<Void> onLogoutSuccess(WebFilterExchange webFilterExchange, Authentication authentication) {
        ServerHttpResponse response = webFilterExchange.getExchange().getResponse();
        // 设置headers
        HttpHeaders httpHeaders = response.getHeaders();
        httpHeaders.add("Content-Type", "application/json; charset=UTF-8");
        // 设置body
        ObjectMapper mapper = new ObjectMapper();
        String headToken = webFilterExchange.getExchange().getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        DataBuffer bodyDataBuffer;
        if (jwtUtil.invalidateJwt(headToken)) {
            bodyDataBuffer = response.bufferFactory().wrap(mapper.writeValueAsBytes(R.ok("退出登录成功!")));
        } else {
            response.setStatusCode(HttpStatus.UNAUTHORIZED);
            bodyDataBuffer = response.bufferFactory().wrap(mapper.writeValueAsBytes(R.error(ResponseCode.LOGOUT_FAILURE)));
        }
        return response.writeWith(Mono.just(bodyDataBuffer));
    }

}