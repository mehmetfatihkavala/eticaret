package com.turkcell.odev.services;

import com.turkcell.odev.entity.Customer;
import com.turkcell.odev.repository.CustomerRepository;
import com.turkcell.odev.repository.Irepository;
import java.util.List;

public class CustomerService {


    Irepository<Customer>  customerRepository;
    public CustomerService(Irepository<Customer> customerRepository){
        this.customerRepository=customerRepository;
    }

    public void addCustomer(Customer customer){
        if (customer.getEmail().length()<4)
            return;
        if(!customer.getEmail().contains("@"))
            return;
        if (customer.getName().length()<2)
            return;

        customerRepository.save(customer);
        System.out.println(customer.getName()+"İsimli Müşteri kaydedildi..");
    }
    public String findCustomer(int id){
        return customerRepository.findById(id).getName();
    }





}
