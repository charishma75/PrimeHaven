package com.primehaven.inquiry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class PrimeHavenInquiryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PrimeHavenInquiryServiceApplication.class, args);
    }
}
