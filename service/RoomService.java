package com.jdbcconnectivity.HotelManagement.service;

import com.jdbcconnectivity.HotelManagement.model.Room;
import java.util.List;

public interface RoomService {
    void addRoom(Room room);
    List<Room> getAllRooms();
    List<Room> getAvailableRooms();
    void updateRoomStatus(int roomId, String status);
}
