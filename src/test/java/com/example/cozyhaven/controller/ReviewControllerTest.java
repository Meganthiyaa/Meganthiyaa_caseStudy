package com.example.cozyhaven.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.hexaware.cozyhaven.dto.ReviewDto;
import com.hexaware.cozyhaven.entity.Review;

@SpringBootTest
class ReviewControllerTest {

    @Autowired
    private RestTemplate restTemplate;

    @Test
    void testAddReview() {

        ReviewDto dto = new ReviewDto();

        dto.setRating(5);
        dto.setComment("Excellent Stay");

        ResponseEntity<Review> response =
                restTemplate.postForEntity(
                        "http://localhost:8080/reviews",
                        dto,
                        Review.class);

        Review review = response.getBody();

        assertNotNull(review);
        assertEquals(5, review.getRating());
    }

    @Test
    void testGetReviewById() {

        Long reviewId = 1L;

        Review review =
                restTemplate.getForObject(
                        "http://localhost:8080/reviews/" + reviewId,
                        Review.class);

        assertNotNull(review);
    }

    @Test
    void testDeleteReview() {

        Long reviewId = 1L;

        restTemplate.delete(
                "http://localhost:8080/reviews/" + reviewId);

        assertThrows(Exception.class, () -> {

            restTemplate.getForObject(
                    "http://localhost:8080/reviews/" + reviewId,
                    Review.class);
        });
    }
}