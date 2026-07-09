package com.hexaware.cozyhaven.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.cozyhaven.dto.ReviewDto;
import com.hexaware.cozyhaven.entity.Hotel;
import com.hexaware.cozyhaven.entity.Review;
import com.hexaware.cozyhaven.entity.User;
import com.hexaware.cozyhaven.exception.HotelNotFoundException;
import com.hexaware.cozyhaven.exception.ReviewNotFoundException;
import com.hexaware.cozyhaven.exception.UserNotFoundException;
import com.hexaware.cozyhaven.repository.HotelRepository;
import com.hexaware.cozyhaven.repository.ReviewRepository;
import com.hexaware.cozyhaven.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ReviewServiceImpl implements IReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HotelRepository hotelRepository;

    @Override
    public Review addReview(ReviewDto reviewDto) {

        User user = userRepository.findById(reviewDto.getUserId())
                .orElseThrow(() ->
                        new UserNotFoundException("User not found."));

        Hotel hotel = hotelRepository.findById(reviewDto.getHotelId())
                .orElseThrow(() ->
                        new HotelNotFoundException("Hotel not found."));

        if (reviewRepository.existsByUserAndHotel(user, hotel)) {
            throw new RuntimeException("You have already reviewed this hotel.");
        }

        Review review = new Review();

        review.setUser(user);
        review.setHotel(hotel);
        review.setRating(reviewDto.getRating());
        review.setComment(reviewDto.getComment());

        return reviewRepository.save(review);
    }

    @Override
    public Review getReviewById(Long reviewId) {

        return reviewRepository.findById(reviewId)
                .orElseThrow(() ->
                        new ReviewNotFoundException(
                                "Review not found with id : " + reviewId));
    }

    @Override
    public List<Review> getAllReviews() {

        return reviewRepository.findAll();
    }

    @Override
    public Review updateReview(Long reviewId, ReviewDto reviewDto) {

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() ->
                        new ReviewNotFoundException(
                                "Review not found with id : " + reviewId));

        review.setRating(reviewDto.getRating());
        review.setComment(reviewDto.getComment());

        return reviewRepository.save(review);
    }

    @Override
    public void deleteReview(Long reviewId) {

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() ->
                        new ReviewNotFoundException(
                                "Review not found with id : " + reviewId));

        reviewRepository.delete(review);
    }
}














