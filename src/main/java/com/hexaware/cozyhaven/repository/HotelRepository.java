package com.hexaware.cozyhaven.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.cozyhaven.entity.Hotel;
import com.hexaware.cozyhaven.entity.HotelOwner;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {

    // Hotels owned by a specific hotel owner
    List<Hotel> findByHotelOwner(HotelOwner hotelOwner);

    // Search by city
    List<Hotel> findByCityIgnoreCase(String city);

    // Search by location
    List<Hotel> findByLocationIgnoreCase(String location);

    // Search by hotel name
    List<Hotel> findByHotelNameContainingIgnoreCase(String hotelName);

    // Search by city and minimum rating
    List<Hotel> findByCityIgnoreCaseAndAverageRatingGreaterThanEqual(
            String city,
            double averageRating
    );
}

















//package com.hexaware.cozyhaven.repository;
//
//import java.util.List;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import com.hexaware.cozyhaven.entity.Hotel;
//
//@Repository
//public interface HotelRepository extends JpaRepository<Hotel, Long> {
//	 List<Hotel> findByLocationIgnoreCase(String location);
//
//}