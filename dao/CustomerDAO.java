package com.jdbcconnectivity.HotelManagement.dao;

import com.jdbcconnectivity.HotelManagement.model.Customer;
import java.util.List;

public interface CustomerDAO {
    void add(Customer customer);
    List<Customer> getAll();
}
