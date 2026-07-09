package com.hexaware.cozyhaven.service;

import java.util.List;

import com.hexaware.cozyhaven.dto.RoomDto;
import com.hexaware.cozyhaven.entity.Room;

public interface IRoomService {
	
	public Room addRoom(RoomDto roomDto);

    public Room getRoomById(Long roomId);

    public List<Room> getAllRooms();

    public Room updateRoom(Long roomId, RoomDto roomDto);

    public void deleteRoom(Long roomId);
    public List<Room> getRoomsByHotel(Long hotelId);
   
    public List<Room> getAvailableRooms(Long hotelId);

    public List<Room> getRoomsByType(String roomType);

    public List<Room> getRoomsByBudget(double maxPrice);

    public List<Room> getRoomsByCapacity(int capacity);
}
