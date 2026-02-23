package com.learning.order_service.service;

import com.learning.order_service.dto.OrderRequest;
import com.learning.order_service.dto.OrderResponse;
import com.learning.order_service.feign_service.CustomerClient;
import com.learning.order_service.model.Customer;
import com.learning.order_service.model.Order;
import com.learning.order_service.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class OrderService implements OrderDao {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CustomerClient customerClient;

    @Override
    public Order createOrder(OrderRequest orderRequest) {
        Customer customer = customerClient.getCustomerById(orderRequest.getCustomerId());
        if(customer==null){
            throw new RuntimeException("Customer not Found Exception");
        }
        Order order = new Order(orderRequest.getOrderName(),orderRequest.getPrice(),orderRequest.getQuantity(),orderRequest.getCustomerId());
         return orderRepository.save(order);
    }

    @Override
    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findByCustomerId(id);
        if(order==null){
            throw new RuntimeException("Order Not Found Exception");
        }
       List <Customer> customer = Collections.singletonList(customerClient.getCustomerById(order.getCustomerId()));
        if(customer==null){
            throw new RuntimeException("Customer not Found Exception");
        }
        return new OrderResponse(order.getId(),order.getOrderName(),order.getPrice(),order.getQuantity(),customer);
    }
}
