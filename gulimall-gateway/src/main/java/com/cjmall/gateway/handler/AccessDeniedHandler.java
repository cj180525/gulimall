package com.cjmall.gateway.handler;

import com.cjmall.commonutils.constant.ResponseCode;
import com.cjmall.commonutils.rest.R;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.server.authorization.ServerAccessDeniedHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * @author cj180
 * @description TODO
 * @date 2024年5月20日 14:26
 */
@Slf4j
@Component
public class AccessDeniedHandler implements ServerAccessDeniedHandler {

    @SneakyThrows
    @Override
    public Mono<Void> handle(ServerWebExchange exchange, AccessDeniedException denied) {
        ServerHttpResponse response = exchange.getResponse();
        log.error("access forbidden path={}", exchange.getRequest().getPath());
        // 设置headers
        response.setStatusCode(HttpStatus.FORBIDDEN);
        response.getHeaders().add("Content-Type", "application/json; charset=UTF-8");
        // 设置body
        ObjectMapper objectMapper = new ObjectMapper();
        DataBuffer dataBuffer = response.bufferFactory().wrap(
                objectMapper.writeValueAsBytes(R.error(ResponseCode.ACCESS_DENIED_FAILURE)));
        return response.writeWith(Mono.just(dataBuffer));
    }

}