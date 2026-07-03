package com.example.caseStudy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.caseStudy.dto.ReviewDto;
import com.example.caseStudy.entity.Review;
import com.example.caseStudy.exception.ReviewNotFoundException;
import com.example.caseStudy.repository.ReviewRepository;

import jakarta.transaction.Transactional;


@Service
@Transactional
public class ReviewServiceImpl implements IReviewService{

	
	 @Autowired
	 private ReviewRepository reviewRepository;
	 
	@Override
	public Review addReview(ReviewDto reviewDto) {
		Review review = new Review();
        review.setRating(reviewDto.getRating());
        review.setComment(reviewDto.getComment());

        return reviewRepository.save(review);
    }

    @Override
    public Review getReviewById(Long reviewId) {
        return reviewRepository.findById(reviewId).orElseThrow(() ->
        new ReviewNotFoundException(
                "Review not found with id: " + reviewId));
    }

    @Override
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    @Override
    public Review updateReview(Long reviewId, ReviewDto reviewDto) {

        Review review = reviewRepository.findById(reviewId).orElseThrow(() ->
        new ReviewNotFoundException(
                "Review not found with id: " + reviewId));

        if (review != null) {

            review.setRating(reviewDto.getRating());
            review.setComment(reviewDto.getComment());

            return reviewRepository.save(review);
        }

        return null;
    }

    @Override
    public void deleteReview(Long reviewId) {
        reviewRepository.deleteById(reviewId);
    }
}