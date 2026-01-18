package com.jdbcconnectivity.HotelManagement.dao.impl;

import com.jdbcconnectivity.HotelManagement.dao.PaymentDAO;
import com.jdbcconnectivity.HotelManagement.model.Payment;
import com.jdbcconnectivity.HotelManagement.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAOImpl implements PaymentDAO {

    public void add(Payment p) {
        String sql = "INSERT INTO payment(booking_id, amount, payment_date, payment_mode) VALUES(?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getBookingId());
            ps.setDouble(2, p.getAmount());
            ps.setDate(3, p.getPaymentDate());
            ps.setString(4, p.getPaymentMode());
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Payment> getAll() {
        List<Payment> list = new ArrayList<>();
        String sql = "SELECT * FROM payment";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Payment p = new Payment();
                p.setPaymentId(rs.getInt("payment_id"));
                p.setBookingId(rs.getInt("booking_id"));
                p.setAmount(rs.getDouble("amount"));
                p.setPaymentDate(rs.getDate("payment_date"));
                p.setPaymentMode(rs.getString("payment_mode"));
                list.add(p);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }
}
