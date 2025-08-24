package com.turkcell.odev.services;

import com.turkcell.odev.entity.Product;
import com.turkcell.odev.repository.Irepository;
import com.turkcell.odev.repository.ProductRepository;

public class ProductService {

    Irepository<Product> productRepository;

    public ProductService(Irepository<Product> productRepository){
        this.productRepository=productRepository;
    }
    public void addProduct(Product product){
        if (product.getName().length()<2)
            return;

        productRepository.save(product);
        product.setStock(product.getStock()+1);
        System.out.println(product.getName()+"Ürün kaydedildi.."+product.getStock());

    }
    //ChatGPT
    public boolean checkStock(int productId, int quantity) {
        Product product = productRepository.findById(productId);
        return product != null && product.getStock() >= quantity;
    }
    public void decreaseStock(int productId, int quantity) {
        Product product = productRepository.findById(productId);
        if (product != null) {
            product.setStock(product.getStock() - quantity);
        }
    }
}
