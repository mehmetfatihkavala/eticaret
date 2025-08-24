package com.turkcell.odev;

import com.turkcell.odev.entity.*;
import com.turkcell.odev.repository.*;
import com.turkcell.odev.services.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        CustomerRepository customerRepo = new CustomerRepository();
        ProductRepository productRepo = new ProductRepository();
        OrderRepository orderRepo = new OrderRepository();

        CustomerService customerService = new CustomerService(customerRepo);
        ProductService productService = new ProductService(productRepo);
        OrderService orderService = new OrderService(orderRepo, productRepo, customerRepo);

        System.out.println("Mini E-Ticaret Uygulaması");

        System.out.print("Kaç müşteri eklemek istiyorsunuz? ");
        int musteriSayisi = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < musteriSayisi; i++) {
            System.out.println((i + 1) + ". Müşteri Bilgileri:");
            System.out.print("ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Ad: ");
            String name = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();
            System.out.print("Telefon: ");
            String phone = scanner.nextLine();

            Customer c = new Customer(id, name, email, phone);
            customerService.addCustomer(c);
        }

        System.out.print("Kaç ürün eklemek istiyorsunuz? ");
        int urunSayisi = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < urunSayisi; i++) {
            System.out.println((i + 1) + ". Ürün Bilgileri:");
            System.out.print("ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Ürün Adı: ");
            String name = scanner.nextLine();
            System.out.print("Fiyat: ");
            double price = scanner.nextDouble();
            System.out.print("Stok Adedi: ");
            int stock = scanner.nextInt();
            scanner.nextLine();

            Product p = new Product(id, name, price, stock);
            productService.addProduct(p);
        }

        System.out.print("Kaç sipariş oluşturmak istiyorsunuz? ");
        int siparisSayisi = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < siparisSayisi; i++) {
            System.out.println((i + 1) + ". Sipariş: ");
            System.out.print("Sipariş ID: ");
            int orderId = scanner.nextInt();
            System.out.print("Müşteri ID: ");
            int customerId = scanner.nextInt();
            System.out.print("Kaç ürün sipariş edilecek? ");
            int itemCount = scanner.nextInt();

            List<OrderItem> items = new ArrayList<>();
            for (int j = 0; j < itemCount; j++) {
                System.out.println("Sipariş Ürünü " + (j + 1) + ":");
                System.out.print("OrderItem ID: ");
                int itemId = scanner.nextInt();
                System.out.print("Ürün ID: ");
                int productId = scanner.nextInt();
                System.out.print("Adet: ");
                int quantity = scanner.nextInt();

                items.add(new OrderItem(itemId, productId, quantity));
            }

            orderService.createOrder(orderId, customerId, items);
        }

        System.out.println("\nİŞLEM ÖZETİ");

        System.out.println("\nMüşteriler: ");
        for (Customer c : customerRepo.findAll()) {
            System.out.println(c);
        }

        System.out.println("\nÜrünler: ");
        for (Product p : productRepo.findAll()) {
            System.out.println(p);
        }

        System.out.println("\nSiparişler: ");
        for (Order o : orderRepo.findAll()) {
            System.out.println(o);
        }

        System.out.println("\nİşlem Tamamlandı!");
    }
}
