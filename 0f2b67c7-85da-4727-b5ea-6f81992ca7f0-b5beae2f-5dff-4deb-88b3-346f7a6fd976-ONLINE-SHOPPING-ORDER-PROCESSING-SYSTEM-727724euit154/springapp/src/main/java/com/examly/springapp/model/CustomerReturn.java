package com.examly.springapp.model;

import java.time.LocalDateTime;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class CustomerReturn {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int customerReturnId;
    private int quantity;
    private LocalDateTime returnDate;
    private String reason;
    @ManyToOne
    @JoinColumn(name="productId")
    private Product product;
    public CustomerReturn() {
    }
    
    public int getCustomerReturnId() {
        return customerReturnId;
    }
    public void setCustomerReturnId(int customerReturnId) {
        this.customerReturnId = customerReturnId;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public LocalDateTime getReturnDate() {
        return returnDate;
    }
    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }
    public String getReason() {
        return reason;
    }
    public void setReason(String reason) {
        this.reason = reason;
    }
    public Product getProduct() {
        return product;
    }
    public void setProduct(Product product) {
        this.product = product;
    }
    
}
