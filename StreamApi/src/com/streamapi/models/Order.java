package com.streamapi.models;

import java.util.List;

public class Order {
    public String customerName;
    public List<Item> items;

    public Order(String customerName, List<Item> items) {
        this.customerName = customerName;
        this.items = items;
    }
}
