package com.primehaven.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutesConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("auth-service", r -> r.path("/auth/**")
                        .uri("lb://PRIMEHAVEN-AUTH-SERVICE"))
                .route("property-service", r -> r.path("/properties/**")
                        .uri("lb://PRIMEHAVEN-PROPERTY-SERVICE"))
                .route("inquiry-service", r -> r.path("/inquiries/**")
                        .uri("lb://PRIMEHAVEN-INQUIRY-SERVICE"))
                .route("visit-service", r -> r.path("/visits/**")
                        .uri("lb://PRIMEHAVEN-VISIT-SERVICE"))
                .build();
    }
}
