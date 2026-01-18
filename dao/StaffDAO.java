package com.jdbcconnectivity.HotelManagement.dao;

import com.jdbcconnectivity.HotelManagement.model.Staff;
import java.util.List;

public interface StaffDAO {
    void add(Staff staff);
    List<Staff> getAll();
}
