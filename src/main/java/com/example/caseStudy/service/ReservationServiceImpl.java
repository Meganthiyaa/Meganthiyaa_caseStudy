package com.example.caseStudy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.caseStudy.dto.ReservationDto;
import com.example.caseStudy.entity.Reservation;
import com.example.caseStudy.exception.ReservationNotFoundException;
import com.example.caseStudy.repository.ReservationRepository;

import jakarta.transaction.Transactional;


@Service
@Transactional
public class ReservationServiceImpl implements IReservationService {

	
	 @Autowired
	 private ReservationRepository reservationRepository;
	 
	@Override
	public Reservation bookRoom(ReservationDto reservationDto) {
		Reservation reservation = new Reservation();
        reservation.setCheckInDate(reservationDto.getCheckInDate());
        reservation.setCheckOutDate(reservationDto.getCheckOutDate());
        reservation.setAdults(reservationDto.getAdults());
        reservation.setChildren(reservationDto.getChildren());
        reservation.setNumberOfRooms(reservationDto.getNumberOfRooms());
        reservation.setTotalFare(reservationDto.getTotalFare());
        reservation.setStatus(reservationDto.getStatus());

        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation getReservationById(Long reservationId) {
        return reservationRepository.findById(reservationId).orElseThrow(() ->
        new ReservationNotFoundException(
                "Reservation not found with id: " + reservationId));
    }

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation updateReservation(Long reservationId, ReservationDto reservationDto) {

        Reservation reservation = reservationRepository.findById(reservationId).orElseThrow(() ->
        new ReservationNotFoundException(
                "Reservation not found with id: " + reservationId));

        if (reservation != null) {

            reservation.setCheckInDate(reservationDto.getCheckInDate());
            reservation.setCheckOutDate(reservationDto.getCheckOutDate());
            reservation.setAdults(reservationDto.getAdults());
            reservation.setChildren(reservationDto.getChildren());
            reservation.setNumberOfRooms(reservationDto.getNumberOfRooms());
            reservation.setTotalFare(reservationDto.getTotalFare());
            reservation.setStatus(reservationDto.getStatus());

            return reservationRepository.save(reservation);
        }

        return null;
    }

    @Override
    public void cancelReservation(Long reservationId) {
        reservationRepository.deleteById(reservationId);
    }
}