package com.heima.app.gateway.filter;

import com.heima.app.gateway.util.AppJwtUtil;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class AuthorizeFilter implements GlobalFilter, Ordered {
    /**
     * 过滤器的具体逻辑
     * @param exchange  封装了request和response对象
     * @param chain 过滤器链对象
     * @return  返回值是一个Mono类型的响应结果，表示请求的继续执行
     */
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // 获取请求对象
        ServerHttpResponse response = exchange.getResponse();
        ServerHttpRequest request = exchange.getRequest();
        log.info("进入了网关过滤器");
        //判断是否是登录请求，如果是登录请求，直接放行
        if (request.getURI().getPath().contains("/login")) {
            return chain.filter(exchange);
        }
        // 1.获取请求参数
        String token = request.getHeaders().getFirst("token");
        // 2.判断请求参数是否为空
        if (StringUtils.isEmpty(token)) {
            // 3.如果为空，返回401状态码
            response.setStatusCode(HttpStatus.UNAUTHORIZED);
            return response.setComplete();  //请求结束
        }
        // 4.如果不为空，判断token是否正确
        try {
            // 5.如果正确，放行
            Claims claimsBody = AppJwtUtil.getClaimsBody(token);
            int i = AppJwtUtil.verifyToken(claimsBody);
            if (i == 1 || i == 2){
                response.setStatusCode(HttpStatus.UNAUTHORIZED);
                return response.setComplete();  //请求结束
            }
            return chain.filter(exchange);
        } catch (Exception e) {
            // 6.如果不正确，返回401状态码
            response.setStatusCode(HttpStatus.UNAUTHORIZED);
            return response.setComplete();  //请求结束
        }
    }

    /**
     * 过滤器的执行顺序，返回值越小，执行优先级越高
     * @return  返回值越小，执行优先级越高
     */
    @Override
    public int getOrder() {
        return 0;
    }
}
