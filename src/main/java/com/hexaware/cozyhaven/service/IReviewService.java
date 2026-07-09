package com.hexaware.cozyhaven.service;

import java.util.List;

import com.hexaware.cozyhaven.dto.ReviewDto;
import com.hexaware.cozyhaven.entity.Review;

public interface IReviewService {
	
	 public Review addReview(ReviewDto reviewDto);

	 public Review getReviewById(Long reviewId);

	 public List<Review> getAllReviews();

	 public Review updateReview(Long reviewId, ReviewDto reviewDto);

	 public void deleteReview(Long reviewId);
}
