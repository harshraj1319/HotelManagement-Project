package com.jdbcconnectivity.HotelManagement.service;

import com.jdbcconnectivity.HotelManagement.model.Payment;
import java.util.List;

public interface PaymentService {
    void addPayment(Payment payment);
    List<Payment> getPayments();
}
