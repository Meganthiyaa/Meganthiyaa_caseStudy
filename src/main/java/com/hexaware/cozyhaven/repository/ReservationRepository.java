package com.hexaware.cozyhaven.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.cozyhaven.entity.Reservation;
import com.hexaware.cozyhaven.entity.Room;
import com.hexaware.cozyhaven.entity.User;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // All reservations of a user
    List<Reservation> findByUser(User user);

    // Reservations for a room
    List<Reservation> findByRoom(Room room);

    // Reservations by status
    List<Reservation> findByReservationStatus(String reservationStatus);

    // Reservations of a user by status
    List<Reservation> findByUserAndReservationStatus(User user, String reservationStatus);

    // Reservations between dates
    List<Reservation> findByCheckInDateBetween(LocalDate startDate, LocalDate endDate);

    // Check if a room is already booked for a given period
    List<Reservation> findByRoomAndCheckOutDateGreaterThanEqualAndCheckInDateLessThanEqual(
            Room room,
            LocalDate checkInDate,
            LocalDate checkOutDate
    );
}





















//package com.hexaware.cozyhaven.repository;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import com.hexaware.cozyhaven.entity.Reservation;
//
//@Repository
//public interface ReservationRepository extends JpaRepository<Reservation,Long>{
//
//}
