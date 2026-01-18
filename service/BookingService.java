package com.jdbcconnectivity.HotelManagement.service;

import com.jdbcconnectivity.HotelManagement.model.Booking;
import java.util.List;

public interface BookingService {
    void addBooking(Booking booking);
    List<Booking> getBookings();
}
