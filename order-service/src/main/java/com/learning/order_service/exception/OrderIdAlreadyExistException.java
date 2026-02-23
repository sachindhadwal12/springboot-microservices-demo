package com.learning.order_service.exception;

public class OrderIdAlreadyExistException extends RuntimeException{
    public OrderIdAlreadyExistException(String message) {
        super(message);
    }
}
