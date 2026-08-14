package com.cjmall.gateway.handler;

import com.cjmall.commonutils.constant.ResponseCode;
import com.cjmall.commonutils.rest.R;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.server.WebFilterExchange;
import org.springframework.security.web.server.authentication.ServerAuthenticationFailureHandler;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.HashMap;

/**
 * @description TODO
 * @author cj180
 * @date 2024年5月20日 14:26
 */
@Slf4j
@Component
public class AuthenticationFailHandler implements ServerAuthenticationFailureHandler {

    @SneakyThrows
    @Override
    public Mono<Void> onAuthenticationFailure(WebFilterExchange webFilterExchange, AuthenticationException e) {
        ServerHttpResponse response = webFilterExchange.getExchange().getResponse();
        log.error("access forbidden path={}", webFilterExchange.getExchange().getRequest().getPath());
        // 设置headers
        response.setStatusCode(HttpStatus.FORBIDDEN);
        response.getHeaders().add("Content-Type", "application/json; charset=UTF-8");
        // 设置body
        ObjectMapper mapper = new ObjectMapper();
        DataBuffer dataBuffer = response.bufferFactory().wrap(mapper.writeValueAsBytes(R.error(ResponseCode.LOGIN_FAILURE)));
        return response.writeWith(Mono.just(dataBuffer));
    }
}