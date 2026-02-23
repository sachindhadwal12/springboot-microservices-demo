package com.learning.order_service.exception;

import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpServerErrorException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(OrderIdAlreadyExistException.class)
    public ResponseEntity<String> handleOrderIdAlreadyExistException(OrderIdAlreadyExistException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);

    }
    @ExceptionHandler(OrderIdNotFoundException.class)
    public ResponseEntity<String> handleOrderIdNotFoundException(OrderIdNotFoundException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }

//    @ExceptionHandler(RuntimeException.class)
//    public ResponseEntity<String> handleRuntimeException(RuntimeException e) {
//        return new ResponseEntity<>("Service is Down Please Try After Some time", HttpStatus.INTERNAL_SERVER_ERROR);
//    }
}
