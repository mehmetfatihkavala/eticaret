package com.turkcell.odev.repository;

import java.util.ArrayList;
import java.util.List;

public class ProductRepository implements Irepository<com.turkcell.odev.entity.Product> {

    List<com.turkcell.odev.entity.Product> products=new ArrayList<>();

    @Override
    public List<com.turkcell.odev.entity.Product> findAll(){
        return products;
    }

    @Override
    public com.turkcell.odev.entity.Product findById(int id){
        return products.stream()
                .filter(product -> product.getId()==id)
                .findFirst().orElse(null);
    }
    @Override
    public void save(com.turkcell.odev.entity.Product product){
        products.add(product);
    }
    @Override
    public void delete(com.turkcell.odev.entity.Product product){
        products.remove(product);
    }

}
