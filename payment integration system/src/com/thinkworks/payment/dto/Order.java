package com.thinkworks.payment.dto;

import java.time.LocalDateTime;

public class Order extends Base {

    private String orderName;
    private String orderId;
    private LocalDateTime orderedAt;

    public Order(String orderName, String orderId, LocalDateTime orderedAt){

        this.orderName = orderName;
        this.orderId = orderId;
        this.orderedAt = orderedAt;
    }

    public String getOrderName() {
        return orderName;
    }

    public void setOrderName(String orderName) {
        this.orderName = orderName;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public LocalDateTime getOrderedAt() {
        return orderedAt;
    }

    public void setOrderedAt(LocalDateTime orderedAt) {
        this.orderedAt = orderedAt;
    }

    @Override
    public void orderedAt() {

        System.out.println("the order was placed at: " + getTime());
    }

    @Override
    public void orderedBy() {

        System.out.println("the order was placed by: " + getName());
    }
}
