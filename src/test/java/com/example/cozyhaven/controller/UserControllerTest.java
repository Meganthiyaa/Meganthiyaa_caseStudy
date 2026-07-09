package com.example.cozyhaven.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.hexaware.cozyhaven.dto.UserDto;
import com.hexaware.cozyhaven.entity.User;

@SpringBootTest
class UserControllerTest {

    @Autowired
    private RestTemplate restTemplate;

    @Test
    void testRegisterUser() {

        UserDto userDto = new UserDto();

        userDto.setName("Megan");
        userDto.setEmail("megan@gmail.com");
        userDto.setPassword("123456");
        userDto.setGender("Female");
        userDto.setPhoneNumber("9876543210");
        userDto.setAddress("Erode");

        ResponseEntity<User> response =
                restTemplate.postForEntity(
                        "http://localhost:8080/users/register",
                        userDto,
                        User.class);

        User user = response.getBody();

        assertNotNull(user);
        assertEquals("Megan", user.getName());
    }

    @Test
    void testGetUserById() {

        Long userId = 1L;

        User user = restTemplate.getForObject(
                "http://localhost:8080/users/" + userId,
                User.class);

        assertNotNull(user);
    }

    @Test
    void testDeleteUser() {

        Long userId = 1L;

        restTemplate.delete(
                "http://localhost:8080/users/" + userId);

        assertThrows(Exception.class, () -> {

            restTemplate.getForObject(
                    "http://localhost:8080/users/" + userId,
                    User.class);
        });
    }
}