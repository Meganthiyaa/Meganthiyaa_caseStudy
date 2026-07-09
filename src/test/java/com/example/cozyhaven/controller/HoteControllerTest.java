package com.example.cozyhaven.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.hexaware.cozyhaven.dto.HotelDto;
import com.hexaware.cozyhaven.entity.Hotel;

@SpringBootTest
class HotelControllerTest {

    @Autowired
    private RestTemplate restTemplate;

    @Test
    void testAddHotel() {

        HotelDto hotelDto = new HotelDto();
        hotelDto.setHotelName("Grand Palace");
        hotelDto.setLocation("Chennai");
        hotelDto.setDescription("Luxury Hotel");
        hotelDto.setAmenities("WiFi, Pool");
        hotelDto.setImageUrl("hotel.jpg");

        ResponseEntity<Hotel> response =
                restTemplate.postForEntity(
                        "http://localhost:8080/hotels",
                        hotelDto,
                        Hotel.class);

        Hotel hotel = response.getBody();

        assertNotNull(hotel);
        assertEquals("Grand Palace", hotel.getHotelName());
    }

    @Test
    void testGetHotelById() {

        Long hotelId = 1L;

        Hotel hotel = restTemplate.getForObject(
                "http://localhost:8080/hotels/" + hotelId,
                Hotel.class);

        assertNotNull(hotel);
    }

    @Test
    void testDeleteHotel() {

        Long hotelId = 1L;

        restTemplate.delete(
                "http://localhost:8080/hotels/" + hotelId);

        assertThrows(Exception.class, () -> {

            restTemplate.getForObject(
                    "http://localhost:8080/hotels/" + hotelId,
                    Hotel.class);
        });
    }
}