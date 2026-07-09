package com.hexaware.cozyhaven.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.cozyhaven.dto.RoomDto;
import com.hexaware.cozyhaven.entity.Hotel;
import com.hexaware.cozyhaven.entity.Room;
import com.hexaware.cozyhaven.exception.HotelNotFoundException;
import com.hexaware.cozyhaven.exception.RoomNotFoundException;
import com.hexaware.cozyhaven.repository.HotelRepository;
import com.hexaware.cozyhaven.repository.RoomRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class RoomServiceImpl implements IRoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private HotelRepository hotelRepository;

    @Override
    public Room addRoom(RoomDto roomDto) {

        Hotel hotel = hotelRepository.findById(roomDto.getHotelId())
                .orElseThrow(() ->
                        new HotelNotFoundException("Hotel not found."));

        Room room = new Room();

        room.setHotel(hotel);
        room.setRoomType(roomDto.getRoomType());
        room.setPricePerNight(roomDto.getPricePerNight());
        room.setCapacity(roomDto.getCapacity());
        room.setTotalRooms(roomDto.getTotalRooms());
        room.setAvailableRooms(roomDto.getAvailableRooms());
        room.setAmenities(roomDto.getAmenities());
        room.setAvailable(roomDto.getAvailableRooms() > 0);

        return roomRepository.save(room);
    }

    @Override
    public Room getRoomById(Long roomId) {

        return roomRepository.findById(roomId)
                .orElseThrow(() ->
                        new RoomNotFoundException("Room not found with id : " + roomId));
    }

    @Override
    public List<Room> getAllRooms() {

        return roomRepository.findAll();
    }

    @Override
    public Room updateRoom(Long roomId, RoomDto roomDto) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() ->
                        new RoomNotFoundException("Room not found with id : " + roomId));

        Hotel hotel = hotelRepository.findById(roomDto.getHotelId())
                .orElseThrow(() ->
                        new HotelNotFoundException("Hotel not found."));

        room.setHotel(hotel);
        room.setRoomType(roomDto.getRoomType());
        room.setPricePerNight(roomDto.getPricePerNight());
        room.setCapacity(roomDto.getCapacity());
        room.setTotalRooms(roomDto.getTotalRooms());
        room.setAvailableRooms(roomDto.getAvailableRooms());
        room.setAmenities(roomDto.getAmenities());
        room.setAvailable(roomDto.getAvailableRooms() > 0);

        return roomRepository.save(room);
    }

    @Override
    public void deleteRoom(Long roomId) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() ->
                        new RoomNotFoundException("Room not found with id : " + roomId));

        roomRepository.delete(room);
    }

    @Override
    public List<Room> getRoomsByHotel(Long hotelId) {

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() ->
                        new HotelNotFoundException("Hotel not found."));

        return roomRepository.findByHotel(hotel);
    }

    @Override
    public List<Room> getAvailableRooms(Long hotelId) {

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() ->
                        new HotelNotFoundException("Hotel not found."));

        return roomRepository.findByHotelAndAvailableTrue(hotel);
    }

    @Override
    public List<Room> getRoomsByType(String roomType) {

        return roomRepository.findByRoomTypeIgnoreCase(roomType);
    }

    @Override
    public List<Room> getRoomsByBudget(double maxPrice) {

        return roomRepository.findByPricePerNightLessThanEqual(maxPrice);
    }

    @Override
    public List<Room> getRoomsByCapacity(int capacity) {

        return roomRepository.findByCapacityGreaterThanEqual(capacity);
    }
}
























//package com.hexaware.cozyhaven.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.hexaware.cozyhaven.dto.RoomDto;
//import com.hexaware.cozyhaven.entity.Room;
//import com.hexaware.cozyhaven.exception.RoomNotFoundException;
//import com.hexaware.cozyhaven.repository.RoomRepository;
//
//import jakarta.transaction.Transactional;
//
//
//@Service
//@Transactional
//public class RoomServiceImpl implements IRoomService {
//
//	 @Autowired
//	 private RoomRepository roomRepository;
//	 
//	@Override
//	public Room addRoom(RoomDto roomDto) {
//		Room room = new Room();
//        room.setRoomSize(roomDto.getRoomSize());
//        room.setBedType(roomDto.getBedType());
//        room.setMaxOccupancy(roomDto.getMaxOccupancy());
//        room.setBaseFare(roomDto.getBaseFare());
//        room.setAcAvailable(roomDto.getAcAvailable());
//        room.setAvailable(roomDto.getAvailable());
//
//        return roomRepository.save(room);
//    }
//
//    @Override
//    public Room getRoomById(Long roomId) {
//        return roomRepository.findById(roomId).orElseThrow(() ->
//        new RoomNotFoundException(
//                "Room not found with id: " + roomId));
//    }
//
//    @Override
//    public List<Room> getAllRooms() {
//        return roomRepository.findAll();
//    }
//
//    @Override
//    public Room updateRoom(Long roomId, RoomDto roomDto) {
//
//        Room room = roomRepository.findById(roomId).orElseThrow(() ->
//        new RoomNotFoundException(
//                "Room not found with id: " + roomId));
//
//        if (room != null) {
//
//            room.setRoomSize(roomDto.getRoomSize());
//            room.setBedType(roomDto.getBedType());
//            room.setMaxOccupancy(roomDto.getMaxOccupancy());
//            room.setBaseFare(roomDto.getBaseFare());
//            room.setAcAvailable(roomDto.getAcAvailable());
//            room.setAvailable(roomDto.getAvailable());
//
//            return roomRepository.save(room);
//        }
//
//        return null;
//    }
//
//    @Override
//    public void deleteRoom(Long roomId) {
//        roomRepository.deleteById(roomId);
//    }
//}