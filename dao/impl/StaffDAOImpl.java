package com.jdbcconnectivity.HotelManagement.dao.impl;

import com.jdbcconnectivity.HotelManagement.dao.StaffDAO;
import com.jdbcconnectivity.HotelManagement.model.Staff;
import com.jdbcconnectivity.HotelManagement.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StaffDAOImpl implements StaffDAO {

    public void add(Staff s) {
        String sql = "INSERT INTO staff(name, role, salary) VALUES(?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getRole());
            ps.setDouble(3, s.getSalary());
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Staff> getAll() {
        List<Staff> list = new ArrayList<>();
        String sql = "SELECT * FROM staff";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Staff s = new Staff();
                s.setStaffId(rs.getInt("staff_id"));
                s.setName(rs.getString("name"));
                s.setRole(rs.getString("role"));
                s.setSalary(rs.getDouble("salary"));
                list.add(s);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }
}
