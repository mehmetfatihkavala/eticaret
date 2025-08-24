package com.turkcell.odev.services;

import com.turkcell.odev.entity.Customer;
import com.turkcell.odev.entity.Order;
import com.turkcell.odev.entity.OrderItem;
import com.turkcell.odev.entity.Product;
import com.turkcell.odev.repository.CustomerRepository;
import com.turkcell.odev.repository.Irepository;
import com.turkcell.odev.repository.OrderRepository;
import com.turkcell.odev.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private OrderRepository orderRepository;
    private ProductRepository productRepository;
    private CustomerRepository customerRepository;

    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository,
                        CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
    }

    public void createOrder(int orderId, int customerId, List<OrderItem> items) {
        Customer customer = customerRepository.findById(customerId);
        if (customer == null) {
            System.out.println("Müşteri bulunamadı!");
            return;
        }

        double total = 0;
        List<OrderItem> validItems = new ArrayList<>();

        for (OrderItem item : items) {
            Product product = productRepository.findById(item.getProductId());
            if (product != null && product.getStock() >= item.getQuantity()) {
                double price = item.getQuantity() * product.getPrice();
                total += price;
                item.setPrice(price);

                // stok düş
                product.setStock(product.getStock() - item.getQuantity());
                validItems.add(item);
                System.out.println("Sipariş Özeti: ");
                System.out.println("Müşteri: "+customer.getName());
                System.out.println("Alınan ürün: " +product.getName());

                System.out.println("Toplam fiyat: " +total);
            } else {
                System.out.println("Stok yetersiz: " + (product != null ? product.getName() : "Bilinmeyen ürün"));
            }
        }

        Order order = new Order(orderId, customerId, validItems, total);
        orderRepository.save(order);

        System.out.println("Sipariş oluşturuldu! " + order);
    }
}
