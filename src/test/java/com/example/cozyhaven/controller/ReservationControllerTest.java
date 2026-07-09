package com.example.cozyhaven.controller;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.client.RestTemplate;

import com.hexaware.cozyhaven.dto.ReservationDto;
import com.hexaware.cozyhaven.entity.Reservation;

@SpringBootTest
class ReservationControllerTest {


    @Autowired
    private RestTemplate restTemplate;


    @Test
    void testBookRoom() {


        ReservationDto dto = new ReservationDto();

        dto.setUserId(1L);
        dto.setRoomId(1L);

        dto.setCheckInDate(
                LocalDate.now().plusDays(1)
        );

        dto.setCheckOutDate(
                LocalDate.now().plusDays(3)
        );

        dto.setNumberOfGuests(2);

        dto.setTotalAmount(5000.0);

        dto.setReservationStatus("BOOKED");


        Reservation reservation =
                restTemplate.postForObject(
                        "http://localhost:8080/reservations",
                        dto,
                        Reservation.class);


        assertNotNull(reservation);

    }



    @Test
    void testGetReservationById() {


        Long reservationId = 1L;


        Reservation reservation =
                restTemplate.getForObject(
                        "http://localhost:8080/reservations/"
                        + reservationId,
                        Reservation.class);


        assertNotNull(reservation);

    }



    @Test
    void testDeleteReservation() {


        Long reservationId = 1L;


        restTemplate.delete(
                "http://localhost:8080/reservations/"
                + reservationId);


        assertThrows(Exception.class, () -> {


            restTemplate.getForObject(
                    "http://localhost:8080/reservations/"
                    + reservationId,
                    Reservation.class);

        });

    }

}



































//package com.example.cozyhaven.controller;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.client.RestTemplate;
//
//import com.hexaware.cozyhaven.dto.ReservationDto;
//import com.hexaware.cozyhaven.entity.Reservation;
//
//@SpringBootTest
//class ReservationControllerTest {
//
//    @Autowired
//    private RestTemplate restTemplate;
//
//    @Test
//    void testBookRoom() {
//
//        ReservationDto dto = new ReservationDto();
//
//        dto.setAdults(2);
//        dto.setChildren(1);
//        dto.setNumberOfRooms(1);
//        dto.setTotalFare(5000.0);
//        dto.setStatus("CONFIRMED");
//
//        ResponseEntity<Reservation> response =
//                restTemplate.postForEntity(
//                        "http://localhost:8080/reservations",
//                        dto,
//                        Reservation.class);
//
//        Reservation reservation = response.getBody();
//
//        assertNotNull(reservation);
//        assertEquals("CONFIRMED", reservation.getStatus());
//    }
//
//    @Test
//    void testGetReservationById() {
//
//        Long reservationId = 1L;
//
//        Reservation reservation =
//                restTemplate.getForObject(
//                        "http://localhost:8080/reservations/" + reservationId,
//                        Reservation.class);
//
//        assertNotNull(reservation);
//    }
//
//    @Test
//    void testDeleteReservation() {
//
//        Long reservationId = 1L;
//
//        restTemplate.delete(
//                "http://localhost:8080/reservations/" + reservationId);
//
//        assertThrows(Exception.class, () -> {
//
//            restTemplate.getForObject(
//                    "http://localhost:8080/reservations/" + reservationId,
//                    Reservation.class);
//        });
//    }
//}