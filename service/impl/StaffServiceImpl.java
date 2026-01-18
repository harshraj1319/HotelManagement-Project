package com.jdbcconnectivity.HotelManagement.service.impl;

import com.jdbcconnectivity.HotelManagement.dao.StaffDAO;
import com.jdbcconnectivity.HotelManagement.dao.impl.StaffDAOImpl;
import com.jdbcconnectivity.HotelManagement.model.Staff;
import com.jdbcconnectivity.HotelManagement.service.StaffService;

import java.util.List;

public class StaffServiceImpl implements StaffService {

    private StaffDAO dao = new StaffDAOImpl();

    public void addStaff(Staff staff) {
        dao.add(staff);
    }

    public List<Staff> getStaff() {
        return dao.getAll();
    }
}
