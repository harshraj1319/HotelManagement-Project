package com.jdbcconnectivity.HotelManagement.dao;

import com.jdbcconnectivity.HotelManagement.model.Payment;
import java.util.List;

public interface PaymentDAO {
    void add(Payment payment);
    List<Payment> getAll();
}
