package com.turkcell.odev.entity;

import java.util.List;

public class Order {
    private int id;
    private String name;
    private List<OrderItem> items;

    public Order(int orderId, int customerId, List<OrderItem> validItems, double total) {
    }

    public Order(int id, String name, List<OrderItem> items) {
        this.id = id;
        this.name = name;
        this.items = items;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }
}
