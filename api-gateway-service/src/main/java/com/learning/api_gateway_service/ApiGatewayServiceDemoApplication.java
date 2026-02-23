package com.learning.api_gateway_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ApiGatewayServiceDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayServiceDemoApplication.class, args);
	}

}
