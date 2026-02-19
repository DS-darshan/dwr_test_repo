package com.example.service;

import org.directwebremoting.annotations.RemoteProxy;
import org.directwebremoting.annotations.RemoteMethod;

@RemoteProxy(name = "OrderService")
public class OrderService {

    @RemoteMethod
    public String createOrder(String productId, int quantity) {
        return "ORDER_CREATED";
    }

    @RemoteMethod
    public double calculateTotal(double price, int quantity) {
        return price * quantity;
    }
}
