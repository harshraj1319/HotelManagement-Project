package com.jdbcconnectivity.HotelManagement.service;

import com.jdbcconnectivity.HotelManagement.model.Staff;
import java.util.List;

public interface StaffService {
    void addStaff(Staff staff);
    List<Staff> getStaff();
}
