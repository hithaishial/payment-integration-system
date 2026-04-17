package com.thinkworks.payment.dto;

import com.thinkworks.payment.service.Payment;

public class UPI implements Payment {


    @Override
    public void pay() {
        System.out.println("payment method: UPI");
    }
}
