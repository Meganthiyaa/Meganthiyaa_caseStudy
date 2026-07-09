package com.example.cozyhaven.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.hexaware.cozyhaven.dto.HotelOwnerDto;
import com.hexaware.cozyhaven.entity.HotelOwner;

@SpringBootTest
class HotelOwnerControllerTest {

    @Autowired
    private RestTemplate restTemplate;

    @Test
    void testRegisterHotelOwner() {

        HotelOwnerDto ownerDto = new HotelOwnerDto();

        ownerDto.setName("Raj Kumar");
        ownerDto.setEmail("raj@gmail.com");
        ownerDto.setPassword("raj123");
        ownerDto.setGender("Male");
        ownerDto.setPhoneNumber("9876543210");
        ownerDto.setAddress("Coimbatore");

        ResponseEntity<HotelOwner> response =
                restTemplate.postForEntity(
                        "http://localhost:8080/owners/register",
                        ownerDto,
                        HotelOwner.class);

        HotelOwner owner = response.getBody();

        assertNotNull(owner);
        assertEquals("Raj Kumar", owner.getName());
    }

    @Test
    void testGetHotelOwnerById() {

        Long ownerId = 1L;

        HotelOwner owner = restTemplate.getForObject(
                "http://localhost:8080/owners/" + ownerId,
                HotelOwner.class);

        assertNotNull(owner);
    }

    @Test
    void testDeleteHotelOwner() {

        Long ownerId = 1L;

        restTemplate.delete(
                "http://localhost:8080/owners/" + ownerId);

        assertThrows(Exception.class, () -> {

            restTemplate.getForObject(
                    "http://localhost:8080/owners/" + ownerId,
                    HotelOwner.class);
        });
    }
}