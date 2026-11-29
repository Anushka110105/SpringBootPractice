package org.example;

import org.example.Payment.PaymentService;

public class OrderService {
    OrderService(PaymentService paymentService){
        this.paymentService=paymentService;
    }
    public void PlaceOrder(){
        System.out.println("order placed!");
    }
}

