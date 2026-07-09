package com.example.cozyhaven.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.hexaware.cozyhaven.dto.AdminDto;
import com.hexaware.cozyhaven.entity.Admin;

@SpringBootTest
class AdminControllerTest {

    @Autowired
    private RestTemplate restTemplate;

    @Test
    void testRegisterAdmin() {

        AdminDto adminDto = new AdminDto();

        adminDto.setName("Admin1");
        adminDto.setEmail("admin@gmail.com");
        adminDto.setPassword("admin123");
        adminDto.setGender("Male");
        adminDto.setPhoneNumber("9876543210");
        adminDto.setAddress("Chennai");

        ResponseEntity<Admin> response =
                restTemplate.postForEntity(
                        "http://localhost:8080/admins/register",
                        adminDto,
                        Admin.class);

        Admin admin = response.getBody();

        assertNotNull(admin);
        assertEquals("Admin1", admin.getName());
    }

    @Test
    void testGetAdminById() {

        Long adminId = 1L;

        Admin admin = restTemplate.getForObject(
                "http://localhost:8080/admins/" + adminId,
                Admin.class);

        assertNotNull(admin);
    }

    @Test
    void testDeleteAdmin() {

        Long adminId = 1L;

        restTemplate.delete(
                "http://localhost:8080/admins/" + adminId);

        assertThrows(Exception.class, () -> {

            restTemplate.getForObject(
                    "http://localhost:8080/admins/" + adminId,
                    Admin.class);
        });
    }
}