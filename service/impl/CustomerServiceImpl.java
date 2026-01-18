package com.jdbcconnectivity.HotelManagement.service.impl;

import com.jdbcconnectivity.HotelManagement.dao.CustomerDAO;
import com.jdbcconnectivity.HotelManagement.dao.impl.CustomerDAOImpl;
import com.jdbcconnectivity.HotelManagement.model.Customer;
import com.jdbcconnectivity.HotelManagement.service.CustomerService;

import java.util.List;

public class CustomerServiceImpl implements CustomerService {

    private CustomerDAO dao = new CustomerDAOImpl();

    public void addCustomer(Customer customer) {
        dao.add(customer);
    }

    public List<Customer> getCustomers() {
        return dao.getAll();
    }
}
