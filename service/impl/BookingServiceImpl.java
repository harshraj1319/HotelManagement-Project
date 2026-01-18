package com.jdbcconnectivity.HotelManagement.service.impl;

import com.jdbcconnectivity.HotelManagement.dao.BookingDAO;
import com.jdbcconnectivity.HotelManagement.dao.impl.BookingDAOImpl;
import com.jdbcconnectivity.HotelManagement.model.Booking;
import com.jdbcconnectivity.HotelManagement.service.BookingService;

import java.util.List;

public class BookingServiceImpl implements BookingService {

    private BookingDAO dao = new BookingDAOImpl();

    public void addBooking(Booking booking) {
        dao.add(booking);
    }

    public List<Booking> getBookings() {
        return dao.getAll();
    }
}
