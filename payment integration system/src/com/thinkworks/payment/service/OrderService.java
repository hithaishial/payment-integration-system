package com.thinkworks.payment.service;
import com.thinkworks.payment.dto.Order;

public class OrderService {

    public final Payment payment;

    public OrderService(Payment payment) {
        this.payment = payment;
    }

    public void placeOrder(Order order){

        System.out.println("order ID: " + order.getOrderId());
        System.out.println("order name: " + order.getOrderName());
        System.out.println("order was placed at: " + order.getOrderedAt());
    }

    public void placeOrder(Order[] orders){

        if (orders!=null){
            System.out.println("orders placed: ");
            for(Order order: orders){
                System.out.println("ID = " + order.getOrderId() + ", Name = " + order.getOrderName() + ", Time = " + order.getOrderedAt());
            }
        }
    }
}
