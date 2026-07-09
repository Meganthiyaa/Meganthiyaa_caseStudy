package com.hexaware.cozyhaven.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reviewId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;

    @Column(nullable = false)
    private int rating;

    @Column(length = 1000)
    private String comment;

    public Review() {
    }

    public Review(Long reviewId, User user, Hotel hotel, int rating, String comment) {
        this.reviewId = reviewId;
        this.user = user;
        this.hotel = hotel;
        this.rating = rating;
        this.comment = comment;
    }

    public Long getReviewId() {
        return reviewId;
    }

    public void setReviewId(Long reviewId) {
        this.reviewId = reviewId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5.");
        }
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    @Override
    public String toString() {
        return "Review [reviewId=" + reviewId
                + ", rating=" + rating
                + ", comment=" + comment + "]";
    }
}


























//package com.hexaware.cozyhaven.entity;
//
//import java.time.LocalDate;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.ManyToOne;
//import jakarta.persistence.Table;
//
//@Entity
//@Table(name = "reviews")
//public class Review {
//	 @Id
//	 @GeneratedValue(strategy = GenerationType.IDENTITY)
//	 private Long reviewId;
//
//	 private Integer rating;
//
//	 private String comment;
//
//     private LocalDate reviewDate;
//     
//     @ManyToOne
//     @JoinColumn(name = "user_id")
//     private User user;
//     
//     @ManyToOne
//     @JoinColumn(name = "hotel_id")
//     private Hotel hotel;
//
//	 public Review() {
//		super();
//	 }
//
//	 public Review(Long reviewId, Integer rating, String comment, LocalDate reviewDate, User user, Hotel hotel) {
//		super();
//		this.reviewId = reviewId;
//		this.rating = rating;
//		this.comment = comment;
//		this.reviewDate = reviewDate;
//		this.user = user;
//		this.hotel = hotel;
//	 }
//
//	 public Long getReviewId() {
//		 return reviewId;
//	 }
//
//	 public void setReviewId(Long reviewId) {
//		 this.reviewId = reviewId;
//	 }
//
//	 public Integer getRating() {
//		 return rating;
//	 }
//
//	 public void setRating(Integer rating) {
//		 this.rating = rating;
//	 }
//
//	 public String getComment() {
//		 return comment;
//	 }
//
//	 public void setComment(String comment) {
//		 this.comment = comment;
//	 }
//
//	 public LocalDate getReviewDate() {
//		 return reviewDate;
//	 }
//
//	 public void setReviewDate(LocalDate reviewDate) {
//		 this.reviewDate = reviewDate;
//	 }
//
//	 public User getUser() {
//		 return user;
//	 }
//
//	 public void setUser(User user) {
//		 this.user = user;
//	 }
//
//	 public Hotel getHotel() {
//		 return hotel;
//	 }
//
//	 public void setHotel(Hotel hotel) {
//		 this.hotel = hotel;
//	 }
//
//	 @Override
//	 public String toString() {
//		return "Review [reviewId=" + reviewId + ", rating=" + rating + ", comment=" + comment + ", reviewDate="
//				+ reviewDate + ", user=" + user + ", hotel=" + hotel + "]";
//	 }
//     
//     
//     
//}
