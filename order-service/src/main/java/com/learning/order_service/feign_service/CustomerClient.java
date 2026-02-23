package com.learning.order_service.feign_service;

import com.learning.order_service.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service-demo")
public interface CustomerClient {

    @GetMapping("/api/v1/customer/{id}")
    public Customer getCustomerById(@PathVariable("id") Long id);
}
