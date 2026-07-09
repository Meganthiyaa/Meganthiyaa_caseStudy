package com.hexaware.cozyhaven.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.cozyhaven.entity.HotelOwner;

@Repository
public interface HotelOwnerRepository 
        extends JpaRepository<HotelOwner, Long> {


    Optional<HotelOwner> findByEmail(String email);


    boolean existsByEmail(String email);


    boolean existsByPhoneNumber(String phoneNumber);


    List<HotelOwner> findByNameContainingIgnoreCase(String name);

}