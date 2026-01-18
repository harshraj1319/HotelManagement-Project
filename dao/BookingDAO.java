package com.jdbcconnectivity.HotelManagement.dao;

import com.jdbcconnectivity.HotelManagement.model.Booking;
import java.util.List;

public interface BookingDAO {
    void add(Booking booking);
    List<Booking> getAll();
}
