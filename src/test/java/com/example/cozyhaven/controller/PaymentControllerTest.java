package com.example.cozyhaven.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.hexaware.cozyhaven.dto.PaymentDto;
import com.hexaware.cozyhaven.entity.Payment;

@SpringBootTest
class PaymentControllerTest {

    @Autowired
    private RestTemplate restTemplate;

    @Test
    void testMakePayment() {

        PaymentDto dto = new PaymentDto();

        dto.setAmount(5000.0);
        dto.setPaymentMethod("UPI");
        dto.setPaymentStatus("SUCCESS");

        ResponseEntity<Payment> response =
                restTemplate.postForEntity(
                        "http://localhost:8080/payments",
                        dto,
                        Payment.class);

        Payment payment = response.getBody();

        assertNotNull(payment);
        assertEquals("SUCCESS", payment.getPaymentStatus());
    }

    @Test
    void testGetPaymentById() {

        Long paymentId = 1L;

        Payment payment =
                restTemplate.getForObject(
                        "http://localhost:8080/payments/" + paymentId,
                        Payment.class);

        assertNotNull(payment);
    }

    @Test
    void testDeletePayment() {

        Long paymentId = 1L;

        restTemplate.delete(
                "http://localhost:8080/payments/" + paymentId);

        assertThrows(Exception.class, () -> {

            restTemplate.getForObject(
                    "http://localhost:8080/payments/" + paymentId,
                    Payment.class);
        });
    }
}