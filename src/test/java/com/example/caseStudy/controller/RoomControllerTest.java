package com.example.caseStudy.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.example.caseStudy.dto.RoomDto;
import com.example.caseStudy.entity.Room;

@SpringBootTest
class RoomControllerTest {

    @Autowired
    RestTemplate restTemplate;

    @Test
    void testAddRoom() {

        RoomDto roomDto = new RoomDto();

        roomDto.setRoomSize(250.0);
        roomDto.setBedType("King");
        roomDto.setMaxOccupancy(4);
        roomDto.setBaseFare(3000.0);

        ResponseEntity<Room> response =
                restTemplate.postForEntity(
                        "http://localhost:8080/rooms",
                        roomDto,
                        Room.class);

        Room room = response.getBody();

        assertNotNull(room);
        assertEquals("King", room.getBedType());
    }
    @Test
    void testGetRoomById() {

        Long roomId = 1L;

        Room room = restTemplate.getForObject(
                "http://localhost:8080/rooms/" + roomId,
                Room.class);

        assertNotNull(room);
    }

    @Test
    void testDeleteRoom() {

        Long roomId = 1L;

        restTemplate.delete(
                "http://localhost:8080/rooms/" + roomId);

        assertThrows(Exception.class, () -> {

            restTemplate.getForObject(
                    "http://localhost:8080/rooms/" + roomId,
                    Room.class);
        });
    }
}