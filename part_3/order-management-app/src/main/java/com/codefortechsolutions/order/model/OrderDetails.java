package com.codefortechsolutions.order.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class OrderDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 120)
    private String productName;

    @Column(nullable = false)
    private int quantity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;
    protected OrderDetails() {        // Required by JPA.    
    }
    
    public OrderDetails(String productName, int quantity) {
        replaceDetails(productName, quantity);
        this.status = OrderStatus.CREATED;
    }
    public void replaceDetails(String productName, int quantity) {
        this.productName = productName;
        this.quantity = quantity;
    }
    public Long getId() {        return id;    }
    public String getProductName() {
        return productName;    }
    public int getQuantity() {
        return quantity;
    }
    public OrderStatus getStatus() {
        return status;
    }
}
