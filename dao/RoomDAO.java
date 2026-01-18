package com.jdbcconnectivity.HotelManagement.dao;

import com.jdbcconnectivity.HotelManagement.model.Room;
import java.util.List;

public interface RoomDAO {
    void add(Room room);
    List<Room> getAll();
    List<Room> getAvailableRooms();
    void updateStatus(int roomId, String status);
}
