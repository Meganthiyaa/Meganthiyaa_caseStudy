package com.hexaware.cozyhaven.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.cozyhaven.dto.ReservationDto;
import com.hexaware.cozyhaven.entity.Reservation;
import com.hexaware.cozyhaven.entity.Room;
import com.hexaware.cozyhaven.entity.User;
import com.hexaware.cozyhaven.exception.ReservationNotFoundException;
import com.hexaware.cozyhaven.exception.RoomNotFoundException;
import com.hexaware.cozyhaven.exception.UserNotFoundException;
import com.hexaware.cozyhaven.repository.ReservationRepository;
import com.hexaware.cozyhaven.repository.RoomRepository;
import com.hexaware.cozyhaven.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ReservationServiceImpl implements IReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Override
    public Reservation bookRoom(ReservationDto reservationDto) {

        User user = userRepository.findById(reservationDto.getUserId())
                .orElseThrow(() ->
                        new UserNotFoundException("User not found"));

        Room room = roomRepository.findById(reservationDto.getRoomId())
                .orElseThrow(() ->
                        new RoomNotFoundException("Room not found"));

        if (room.getAvailableRooms() <= 0) {
            throw new RuntimeException("No rooms available.");
        }

        List<Reservation> existingReservations =
                reservationRepository
                        .findByRoomAndCheckOutDateGreaterThanEqualAndCheckInDateLessThanEqual(
                                room,
                                reservationDto.getCheckInDate(),
                                reservationDto.getCheckOutDate());

        if (!existingReservations.isEmpty()) {
            throw new RuntimeException("Room is already booked for the selected dates.");
        }

        Reservation reservation = new Reservation();

        reservation.setUser(user);
        reservation.setRoom(room);
        reservation.setCheckInDate(reservationDto.getCheckInDate());
        reservation.setCheckOutDate(reservationDto.getCheckOutDate());
        reservation.setNumberOfGuests(reservationDto.getNumberOfGuests());
        reservation.setTotalAmount(reservationDto.getTotalAmount());
        reservation.setReservationStatus("BOOKED");

        room.setAvailableRooms(room.getAvailableRooms() - 1);
       
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation getReservationById(Long reservationId) {

        return reservationRepository.findById(reservationId)
                .orElseThrow(() ->
                        new ReservationNotFoundException(
                                "Reservation not found with id : " + reservationId));
    }

    @Override
    public List<Reservation> getAllReservations() {

        return reservationRepository.findAll();
    }

    @Override
    public Reservation updateReservation(Long reservationId,
                                         ReservationDto reservationDto) {

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() ->
                        new ReservationNotFoundException(
                                "Reservation not found with id : " + reservationId));

        reservation.setCheckInDate(reservationDto.getCheckInDate());
        reservation.setCheckOutDate(reservationDto.getCheckOutDate());
        reservation.setNumberOfGuests(reservationDto.getNumberOfGuests());
        reservation.setTotalAmount(reservationDto.getTotalAmount());
        reservation.setReservationStatus(reservationDto.getReservationStatus());

        return reservationRepository.save(reservation);
    }

    @Override
    public void cancelReservation(Long reservationId) {

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() ->
                        new ReservationNotFoundException(
                                "Reservation not found with id : " + reservationId));

        Room room = reservation.getRoom();

        room.setAvailableRooms(room.getAvailableRooms() + 1);
        roomRepository.save(room);

        reservation.setReservationStatus("CANCELLED");

        reservationRepository.save(reservation);
    }
    @Override
    public List<Reservation> getReservationsByUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found"));

        return reservationRepository.findByUser(user);
    }
}


















