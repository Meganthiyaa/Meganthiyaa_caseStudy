package com.hexaware.cozyhaven.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.cozyhaven.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Used for Login
    Optional<User> findByEmail(String email);

    // Check duplicate email during registration
    boolean existsByEmail(String email);

    // Check duplicate phone number
    boolean existsByPhoneNumber(String phoneNumber);
}



























//package com.hexaware.cozyhaven.repository;
//
//import java.util.Optional;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import com.hexaware.cozyhaven.entity.User;
//
//@Repository
//public interface UserRepository extends JpaRepository<User,Long> {
//	User findByEmail(String email);
//}
