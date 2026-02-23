package com.learning.customer_service.model;

import jakarta.persistence.*;
import lombok.Builder;

@Entity
@Table(name = "customer_record")

public class Customer {
    @Id

    private Long id;
    private String customerName;
    private String email;
    private String location;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
