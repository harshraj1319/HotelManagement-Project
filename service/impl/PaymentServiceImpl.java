package com.jdbcconnectivity.HotelManagement.service.impl;

import com.jdbcconnectivity.HotelManagement.dao.PaymentDAO;
import com.jdbcconnectivity.HotelManagement.dao.impl.PaymentDAOImpl;
import com.jdbcconnectivity.HotelManagement.model.Payment;
import com.jdbcconnectivity.HotelManagement.service.PaymentService;

import java.util.List;

public class PaymentServiceImpl implements PaymentService {

    private PaymentDAO dao = new PaymentDAOImpl();

    public void addPayment(Payment payment) {
        dao.add(payment);
    }

    public List<Payment> getPayments() {
        return dao.getAll();
    }
}
