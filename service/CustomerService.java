package com.jdbcconnectivity.HotelManagement.service;

import com.jdbcconnectivity.HotelManagement.model.Customer;
import java.util.List;

public interface CustomerService {
    void addCustomer(Customer customer);
    List<Customer> getCustomers();
}
