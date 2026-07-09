package com.hexaware.cozyhaven.service;

import java.util.List;

import com.hexaware.cozyhaven.dto.ReservationDto;
import com.hexaware.cozyhaven.entity.Reservation;

public interface IReservationService {
	
	 public Reservation bookRoom(ReservationDto reservationDto);

	 public Reservation getReservationById(Long reservationId);

	 public List<Reservation> getAllReservations();
	 public List<Reservation> getReservationsByUser(Long userId);

	 public Reservation updateReservation(Long reservationId, ReservationDto reservationDto);

	 public void cancelReservation(Long reservationId);
}
