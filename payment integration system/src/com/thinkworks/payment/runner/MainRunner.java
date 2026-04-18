package com.thinkworks.payment.runner;

import com.thinkworks.payment.dto.*;
import com.thinkworks.payment.service.OrderService;
import com.thinkworks.payment.service.Payment;

import java.time.LocalDateTime;

public class MainRunner {

    public static void main(String[] args) {

        Payment payment = new CashOnDelivery();
        Payment payment1 = new Card();
        Payment payment2 = new UPI();
        payment.pay();
//        payment1.pay();
//        payment2.pay();
        Order order1 = new Order("hithaishi", "shdy88", LocalDateTime.now());
        Order order2 = new Order("hithaishi", "2183hf", LocalDateTime.now());
        OrderService orderService = new OrderService(payment);
        orderService.placeOrder(order1);
        Order[] orders = {order1, order2};
        orderService.placeOrder(order1);
        orderService.placeOrder(orders);
    }
}
