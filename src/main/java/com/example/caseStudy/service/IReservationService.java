package com.example.caseStudy.service;

import java.util.List;

import com.example.caseStudy.dto.ReservationDto;
import com.example.caseStudy.entity.Reservation;

public interface IReservationService {
	
	 public Reservation bookRoom(ReservationDto reservationDto);

	 public Reservation getReservationById(Long reservationId);

	 public List<Reservation> getAllReservations();

	 public Reservation updateReservation(Long reservationId, ReservationDto reservationDto);

	 public void cancelReservation(Long reservationId);
}
