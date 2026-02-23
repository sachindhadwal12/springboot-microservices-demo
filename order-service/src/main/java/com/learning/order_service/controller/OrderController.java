package com.learning.order_service.controller;

import com.learning.order_service.dto.OrderRequest;
import com.learning.order_service.dto.OrderResponse;
import com.learning.order_service.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("order")
public class OrderController {

    @Autowired
    private OrderService service;

    @PostMapping
    public ResponseEntity<?>createOrder(@RequestBody OrderRequest orderRequest){
        return new ResponseEntity<>(service.createOrder(orderRequest), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public OrderResponse getOrderById(@PathVariable Long id){
        return service.getOrderById(id);
    }
}
