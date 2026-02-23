package com.learning.order_service.exception;

public class OrderIdNotFoundException extends RuntimeException{
    public OrderIdNotFoundException(String message) {
        super(message);
    }
}
