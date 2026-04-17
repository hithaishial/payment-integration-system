package com.thinkworks.payment.dto;

import com.thinkworks.payment.service.Payment;

public class Card implements Payment {

    @Override
    public void pay() {
        System.out.println("payment method: Card");
    }
}
