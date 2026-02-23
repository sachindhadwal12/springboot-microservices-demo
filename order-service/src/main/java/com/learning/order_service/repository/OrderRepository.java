package com.learning.order_service.repository;

import com.learning.order_service.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends MongoRepository<Order,Long> {
    public Order findByCustomerId(Long id);
}
