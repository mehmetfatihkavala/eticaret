package com.turkcell.odev.repository;

import com.turkcell.odev.entity.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderRepository implements Irepository<Order>{

    List<Order> orders=new ArrayList<Order>();

    @Override
    public List<Order> findAll(){
        return orders;
    }

    @Override
    public Order findById(int id) {
        return orders.stream().filter(order -> order.getId()==id)
                .findFirst().orElse(null);
    }
    @Override
    public void save(Order order){
        orders.add(order);
    }

    @Override
    public void delete(Order order) {
        orders.remove(order);
    }
}
