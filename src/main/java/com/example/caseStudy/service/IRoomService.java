package com.example.caseStudy.service;

import java.util.List;

import com.example.caseStudy.dto.RoomDto;
import com.example.caseStudy.entity.Room;

public interface IRoomService {
	
	public Room addRoom(RoomDto roomDto);

    public Room getRoomById(Long roomId);

    public List<Room> getAllRooms();

    public Room updateRoom(Long roomId, RoomDto roomDto);

    public void deleteRoom(Long roomId);
}
