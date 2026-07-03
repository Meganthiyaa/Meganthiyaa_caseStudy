package com.example.caseStudy.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ReviewDto {
	 private Long reviewId;

	
     
	 @Min(value = 1, message = "Rating must be at least 1")
	 @Max(value = 5, message = "Rating cannot exceed 5")
	 private Integer rating;
	 
	 

	 @NotBlank(message = "Comment is required")
	 private String comment;
	 private LocalDate reviewDate;
	 public ReviewDto() {
		super();
	 }

	 public Integer getRating() {
		 return rating;
	 }

	 public void setRating(Integer rating) {
		 this.rating = rating;
	 }

	 public String getComment() {
		 return comment;
	 }

	 public void setComment(String comment) {
		 this.comment = comment;
	 }

	 public ReviewDto(Long reviewId,
			@Min(value = 1, message = "Rating must be at least 1") @Max(value = 5, message = "Rating cannot exceed 5") Integer rating,
			@NotBlank(message = "Comment is required") String comment, LocalDate reviewDate) {
		super();
		this.reviewId = reviewId;
		this.rating = rating;
		this.comment = comment;
		this.reviewDate = reviewDate;
	 }

	 public Long getReviewId() {
		 return reviewId;
	 }

	 public void setReviewId(Long reviewId) {
		 this.reviewId = reviewId;
	 }

	 public LocalDate getReviewDate() {
		 return reviewDate;
	 }

	 public void setReviewDate(LocalDate reviewDate) {
		 this.reviewDate = reviewDate;
	 }

	
	 
	 
}
