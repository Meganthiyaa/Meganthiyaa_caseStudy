package com.hexaware.cozyhaven.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.cozyhaven.entity.Hotel;
import com.hexaware.cozyhaven.entity.Room;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    // Get all rooms of a hotel
    List<Room> findByHotel(Hotel hotel);
    List<Room> findByHotelHotelId(Long hotelId);

    // Get available rooms of a hotel
    List<Room> findByHotelAndAvailableTrue(Hotel hotel);

    // Search rooms by type
    List<Room> findByRoomTypeIgnoreCase(String roomType);

    // Search available rooms by type
    List<Room> findByRoomTypeIgnoreCaseAndAvailableTrue(String roomType);

    // Search rooms within budget
    List<Room> findByPricePerNightLessThanEqual(double pricePerNight);

    // Search available rooms within budget
    List<Room> findByAvailableTrueAndPricePerNightLessThanEqual(double pricePerNight);

    // Search rooms by capacity
    List<Room> findByCapacityGreaterThanEqual(int capacity);

    // Available rooms by hotel and capacity
    List<Room> findByHotelAndCapacityGreaterThanEqualAndAvailableTrue(
            Hotel hotel,
            int capacity
    );
}





























//package com.hexaware.cozyhaven.repository;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import com.hexaware.cozyhaven.entity.Room;
//
//@Repository
//public interface RoomRepository extends JpaRepository<Room,Long>{
//
//}
