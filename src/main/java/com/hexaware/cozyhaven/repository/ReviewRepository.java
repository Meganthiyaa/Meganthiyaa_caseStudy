package com.hexaware.cozyhaven.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.cozyhaven.entity.Hotel;
import com.hexaware.cozyhaven.entity.Review;
import com.hexaware.cozyhaven.entity.User;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Get all reviews of a hotel
    List<Review> findByHotel(Hotel hotel);

    // Get all reviews posted by a user
    List<Review> findByUser(User user);

    // Get reviews by rating
    List<Review> findByRating(int rating);

    // Get reviews of a hotel with a specific rating
    List<Review> findByHotelAndRating(Hotel hotel, int rating);

    // Check whether a user has already reviewed a hotel
    boolean existsByUserAndHotel(User user, Hotel hotel);
}






















//package com.hexaware.cozyhaven.repository;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import com.hexaware.cozyhaven.entity.Review;
//
//@Repository
//public interface ReviewRepository extends JpaRepository<Review,Long> {
//
//}
