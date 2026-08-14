package com.cjmall.gateway.handler;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.cjmall.gateway.utils.JwtUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.server.context.ServerSecurityContextRepository;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.Collection;

/**
 * @author cj180
 * @description 获取请求token
 * @date 2024年5月20日 14:26
 */
@Slf4j
@Component
public class SecurityRepository implements ServerSecurityContextRepository {

    @Resource
    private JwtUtil jwtUtil;

    @Override
    public Mono<Void> save(ServerWebExchange exchange, SecurityContext context) {
        return Mono.empty();
    }

    @Override
    public Mono<SecurityContext> load(ServerWebExchange exchange) {
        String headToken = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        DecodedJWT jwt = jwtUtil.resolveJwt(headToken);
        if (jwt != null) {
            SecurityContext context = SecurityContextHolder.createEmptyContext();
            Collection<SimpleGrantedAuthority> authorities = new ArrayList<>();
            authorities.add(new SimpleGrantedAuthority(jwtUtil.getRole(jwt)));
            Authentication authentication = new UsernamePasswordAuthenticationToken(null, null, authorities);
            context.setAuthentication(authentication);
            return Mono.just(context);
        }
        return Mono.empty();
    }
}