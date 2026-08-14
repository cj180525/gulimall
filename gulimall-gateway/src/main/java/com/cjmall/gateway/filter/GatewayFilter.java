//package com.cjmall.gateway.filter;
//
//import com.cjmall.commonutils.constant.HttpConst;
//import com.cjmall.commonutils.rest.R;
//import lombok.RequiredArgsConstructor;
//import lombok.SneakyThrows;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.cloud.gateway.filter.GatewayFilterChain;
//import org.springframework.cloud.gateway.filter.GlobalFilter;
//import org.springframework.core.Ordered;
//import org.springframework.core.io.buffer.DataBuffer;
//import org.springframework.http.server.reactive.ServerHttpRequest;
//import org.springframework.http.server.reactive.ServerHttpResponse;
//import org.springframework.stereotype.Component;
//import org.springframework.util.AntPathMatcher;
//import org.springframework.web.server.ServerWebExchange;
//import reactor.core.publisher.Mono;
//
//import java.nio.charset.StandardCharsets;
//
///**
// * @author cj180
// * @description gateway鉴权
// * @date 2024年5月14日 11:30
// */
//@Slf4j
//@Component
//@RequiredArgsConstructor
//public class GatewayFilter implements GlobalFilter, Ordered {
//
//    private final static String[] WHITE_LIST = new String[]{
//            "/api/admin/auth/login"
//    };
//
//    private final static String[] INTERNAL_LIST = new String[]{
//            "/**/inner/**"
//    };
//
//    private final AntPathMatcher antPathMatcher = new AntPathMatcher();
//
//    @SneakyThrows
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
//        ServerHttpRequest request = exchange.getRequest();
//        ServerHttpResponse response = exchange.getResponse();
//        String path = request.getURI().getPath();
//        log.info("当前请求地址：{}", path);
//
//        // 白名单接口直接放行
//        for (String white : WHITE_LIST) {
//            if (antPathMatcher.match(white, path)) {
//                return chain.filter(exchange);
//            }
//        }
//
//        // 内部服务接口，不允许外部访问
//        for (String internal : INTERNAL_LIST) {
//            if (antPathMatcher.match(internal, path)) {
//                return this.out(response, R.error(HttpConst.PERMISSIONS_FAILURE));
//            }
//        }
//
//        // 其他接口，校验用户必须有token
//        String token = request.getHeaders().getFirst("Authorization");
//        if (StringUtils.isNoneBlank(token)) {
////            AdminFeignService feignService = AutowiredBean.getBean(AdminFeignService.class);
////            // 异步调用feign服务接口
////            CompletableFuture<Boolean> flag = CompletableFuture.supplyAsync(
////                    () -> feignService.checkToken(token)
////            ).exceptionally(e -> {
////                log.error("认证失败：{}", e.getMessage());
////                return false;
////            });
////            if (flag.get()) {
////                return chain.filter(exchange);
////            }
//            log.info("开始校验token");
//            return chain.filter(exchange);
//        }
//        return this.out(response, R.error(HttpConst.AUTHORIZED_FAILURE));
//    }
//
//    @Override
//    public int getOrder() {
//        return 0;
//    }
//
//    private Mono<Void> out(ServerHttpResponse response, R r) {
//        byte[] bits = r.asJsonString().getBytes(StandardCharsets.UTF_8);
//        DataBuffer buffer = response.bufferFactory().wrap(bits);
//        response.getHeaders().add("Content-Type", "application/json;charset=UTF-8");
//        return response.writeWith(Mono.just(buffer));
//    }
//}
