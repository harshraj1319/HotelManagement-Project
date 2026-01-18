package com.jdbcconnectivity.HotelManagement.service.impl;

import com.jdbcconnectivity.HotelManagement.dao.RoomDAO;
import com.jdbcconnectivity.HotelManagement.dao.impl.RoomDAOImpl;
import com.jdbcconnectivity.HotelManagement.model.Room;
import com.jdbcconnectivity.HotelManagement.service.RoomService;

import java.util.List;

public class RoomServiceImpl implements RoomService {

    private RoomDAO dao = new RoomDAOImpl();

    public void addRoom(Room room) {
        dao.add(room);
    }

    public List<Room> getAllRooms() {
        return dao.getAll();
    }

    public List<Room> getAvailableRooms() {
        return dao.getAvailableRooms();
    }

    public void updateRoomStatus(int roomId, String status) {
        dao.updateStatus(roomId, status);
    }
}
