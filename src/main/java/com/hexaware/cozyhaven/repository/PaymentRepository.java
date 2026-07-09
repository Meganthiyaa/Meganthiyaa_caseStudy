package com.hexaware.cozyhaven.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.cozyhaven.entity.Payment;
import com.hexaware.cozyhaven.entity.Reservation;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Get payment details for a reservation
    Optional<Payment> findByReservation(Reservation reservation);

    // Get payments by status
    List<Payment> findByPaymentStatus(String paymentStatus);

    // Get payments by payment method
    List<Payment> findByPaymentMethod(String paymentMethod);

    // Check whether payment already exists for a reservation
    boolean existsByReservation(Reservation reservation);

    // Get payments by method and status
    List<Payment> findByPaymentMethodAndPaymentStatus(
            String paymentMethod,
            String paymentStatus
    );
}




















//package com.hexaware.cozyhaven.repository;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import com.hexaware.cozyhaven.entity.Payment;
//
//@Repository
//public interface PaymentRepository extends JpaRepository<Payment,Long>{
//
//}
