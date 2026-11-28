package com.primehaven.gateway.filter;

import java.nio.charset.StandardCharsets;
import java.util.List;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.primehaven.gateway.util.JwtUtil;

import io.jsonwebtoken.Claims;
import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationGlobalFilter implements GlobalFilter, Ordered {

    private final JwtUtil jwtUtil;

    // Public URL prefixes
    private static final List<String> PUBLIC_PREFIXES = List.of(
            "/auth",
            "/swagger-ui",
            "/swagger-ui.html",
            "/v3/api-docs",
            "/actuator",
            "/favicon.ico"
    );

    public JwtAuthenticationGlobalFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getPath().value();
        HttpMethod method = request.getMethod();

        // 1. Check general public endpoints (Auth, Swagger, Actuator, Favicon)
        boolean isPublicPrefix = PUBLIC_PREFIXES.stream().anyMatch(path::startsWith);
        if (isPublicPrefix) {
            return chain.filter(exchange);
        }

        // 2. Whitelist GET /properties/** (public property browsing)
        if (HttpMethod.GET.equals(method) && path.startsWith("/properties")) {
            return chain.filter(exchange);
        }

        // 3. All other requests require valid JWT Bearer Token (e.g. POST/PUT/DELETE /properties, /inquiries/**, /visits/**)
        String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return onError(exchange, "Missing or invalid Authorization header. Expected 'Bearer <token>'", HttpStatus.UNAUTHORIZED);
        }

        String token = authHeader.substring(7).trim();
        if (!jwtUtil.validateToken(token)) {
            return onError(exchange, "Unauthorized: Invalid or expired JWT token", HttpStatus.UNAUTHORIZED);
        }

        try {
            Claims claims = jwtUtil.extractAllClaims(token);
            String username = claims.getSubject();
            String role = claims.get("role", String.class);
            Object userId = claims.get("userId");

            ServerHttpRequest.Builder builder = exchange.getRequest().mutate()
                    .header("X-Auth-User", username != null ? username : "")
                    .header("X-Auth-Role", role != null ? role : "");

            if (userId != null) {
                builder.header("X-Auth-UserId", String.valueOf(userId));
            }

            return chain.filter(exchange.mutate().request(builder.build()).build());

        } catch (Exception e) {
            return onError(exchange, "Unauthorized: Token verification failed", HttpStatus.UNAUTHORIZED);
        }
    }

    private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus httpStatus) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(httpStatus);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);

        String json = String.format("{\"timestamp\": %d, \"status\": %d, \"error\": \"%s\", \"message\": \"%s\", \"path\": \"%s\"}",
                System.currentTimeMillis(),
                httpStatus.value(),
                httpStatus.getReasonPhrase(),
                err,
                exchange.getRequest().getPath().value()
        );

        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        DataBuffer buffer = response.bufferFactory().wrap(bytes);
        return response.writeWith(Mono.just(buffer));
    }

    @Override
    public int getOrder() {
        return -1; // High priority before standard routing
    }
}
