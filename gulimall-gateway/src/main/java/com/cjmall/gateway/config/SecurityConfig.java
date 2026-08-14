package com.cjmall.gateway.config;

import com.cjmall.gateway.handler.*;
import com.cjmall.gateway.service.impl.SecurityUserDetailsImpl;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.DelegatingReactiveAuthenticationManager;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UserDetailsRepositoryReactiveAuthenticationManager;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsConfigurationSource;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;
import reactor.core.publisher.Mono;

import java.util.Collections;
import java.util.LinkedList;

/**
 * @author cj180
 * @description 鉴权配置类
 * @date 2023/8/12 20:28
 */
@Slf4j
@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Resource
    private AuthenticationSuccessHandler authenticationSuccessHandler;
    @Resource
    private AuthenticationFailHandler authenticationFailHandler;
    @Resource
    private AuthenticationEntryPoint authenticationEntryPoint;
    @Resource
    private AccessDeniedHandler accessDeniedHandler;
    @Resource
    private SecurityRepository securityRepository;
    @Resource
    private LogoutSuccessHandler logoutSuccessHandler;
    @Resource
    private SecurityUserDetailsImpl securityUserDetails;

    @Bean
    public SecurityWebFilterChain filterChain(ServerHttpSecurity http) {
        return http
                // 启用跨域拦截
                .cors(conf -> conf.configurationSource(corsConfigurationSource()))
                // 禁用csrf拦截
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                // 禁用http默认设置
                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
                // 认证配置，permitAll无需校验
                .authorizeExchange(conf -> conf
                        .pathMatchers("/api/admin/auth/login").permitAll()
                        .pathMatchers(HttpMethod.OPTIONS).permitAll()
                        .anyExchange().authenticated()
                )
                // 登录设置
                .formLogin(conf -> conf
                        .loginPage("/api/admin/auth/login") // 必须是post请求
                        .authenticationSuccessHandler(authenticationSuccessHandler) // 认证成功
                        .authenticationFailureHandler(authenticationFailHandler) // 登陆验证失败
                )
                // 登出设置
                .logout(conf -> conf
                        .logoutUrl("/api/admin/auth/logout")
                        .logoutSuccessHandler(logoutSuccessHandler) // 设置登出成功处理器
                )
                // 异常处理
                .exceptionHandling(conf -> conf
                        .authenticationEntryPoint(authenticationEntryPoint)
                        .accessDeniedHandler(accessDeniedHandler) // 基于http的接口请求鉴权失败
                )
//                .addFilterBefore(cookieToHeadersFilter, SecurityWebFiltersOrder.HTTP_HEADERS_WRITER)
                .securityContextRepository(securityRepository)
//                .securityContextRepository(NoOpServerSecurityContextRepository.getInstance());//无状态 默认情况下使用的WebSession
                .build();
    }

    @Bean
    public ReactiveAuthenticationManager reactiveAuthenticationManager() {
        LinkedList<ReactiveAuthenticationManager> managers = new LinkedList<>();
        managers.add(authentication -> {
            // 其他登陆方式
            return Mono.empty();
        });
        managers.add(new UserDetailsRepositoryReactiveAuthenticationManager(securityUserDetails));
        return new DelegatingReactiveAuthenticationManager(managers);
    }


    /**
     * Security 跨域处理
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        // 允许所有头请求
        configuration.setAllowedHeaders(Collections.singletonList("*"));
        // 允许所有域请求
        configuration.setAllowedOrigins(Collections.singletonList("*"));
        // 允许所有方法请求
        configuration.setAllowedMethods(Collections.singletonList("*"));
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // 允许所有地址请求
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

}
