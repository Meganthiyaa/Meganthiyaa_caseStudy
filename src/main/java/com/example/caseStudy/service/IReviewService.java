package com.example.caseStudy.service;

import java.util.List;

import com.example.caseStudy.dto.ReviewDto;
import com.example.caseStudy.entity.Review;

public interface IReviewService {
	
	 public Review addReview(ReviewDto reviewDto);

	 public Review getReviewById(Long reviewId);

	 public List<Review> getAllReviews();

	 public Review updateReview(Long reviewId, ReviewDto reviewDto);

	 public void deleteReview(Long reviewId);
}
