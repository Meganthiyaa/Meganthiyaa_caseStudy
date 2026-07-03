package com.example.caseStudy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.caseStudy.dto.RoomDto;
import com.example.caseStudy.entity.Room;
import com.example.caseStudy.exception.RoomNotFoundException;
import com.example.caseStudy.repository.RoomRepository;

import jakarta.transaction.Transactional;


@Service
@Transactional
public class RoomServiceImpl implements IRoomService {

	 @Autowired
	 private RoomRepository roomRepository;
	 
	@Override
	public Room addRoom(RoomDto roomDto) {
		Room room = new Room();
        room.setRoomSize(roomDto.getRoomSize());
        room.setBedType(roomDto.getBedType());
        room.setMaxOccupancy(roomDto.getMaxOccupancy());
        room.setBaseFare(roomDto.getBaseFare());
        room.setAcAvailable(roomDto.getAcAvailable());
        room.setAvailable(roomDto.getAvailable());

        return roomRepository.save(room);
    }

    @Override
    public Room getRoomById(Long roomId) {
        return roomRepository.findById(roomId).orElseThrow(() ->
        new RoomNotFoundException(
                "Room not found with id: " + roomId));
    }

    @Override
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    @Override
    public Room updateRoom(Long roomId, RoomDto roomDto) {

        Room room = roomRepository.findById(roomId).orElseThrow(() ->
        new RoomNotFoundException(
                "Room not found with id: " + roomId));

        if (room != null) {

            room.setRoomSize(roomDto.getRoomSize());
            room.setBedType(roomDto.getBedType());
            room.setMaxOccupancy(roomDto.getMaxOccupancy());
            room.setBaseFare(roomDto.getBaseFare());
            room.setAcAvailable(roomDto.getAcAvailable());
            room.setAvailable(roomDto.getAvailable());

            return roomRepository.save(room);
        }

        return null;
    }

    @Override
    public void deleteRoom(Long roomId) {
        roomRepository.deleteById(roomId);
    }
}