package com.example.jsonview.Model;
import com.example.jsonview.Controller.View;
import com.fasterxml.jackson.annotation.JsonView;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

@Entity(name = "orders")
public class Order {
    @Id
    @GeneratedValue
    @JsonView(View.Public.class)
    private long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @NotBlank
    @JsonView(View.Public.class)
    private String productName;

    @JsonView(View.Public.class)
    private BigDecimal amount;

    @JsonView(View.Public.class)
    private OrderStatus status;

    public Order() {
    }

    public Order(String productName, BigDecimal amount, OrderStatus status) {
        this.productName = productName;
        this.amount = amount;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
    public enum OrderStatus {
        CREATED,
        IN_PROGRESS,
        CONFIRMED
    }

    public void setId(long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", user=" + user +
                ", productName='" + productName + '\'' +
                ", amount=" + amount +
                ", status=" + status +
                '}';
    }
}
