package com.learning.order_service.service;

import com.learning.order_service.dto.OrderRequest;
import com.learning.order_service.dto.OrderResponse;
import com.learning.order_service.exception.OrderIdAlreadyExistException;
import com.learning.order_service.exception.OrderIdNotFoundException;
import com.learning.order_service.model.Order;

public interface OrderDao {
    public Order createOrder(OrderRequest  orderRequest) throws OrderIdAlreadyExistException;
    //Get Order with Customer Details
    public OrderResponse getOrderById(Long id) throws OrderIdNotFoundException;
}
