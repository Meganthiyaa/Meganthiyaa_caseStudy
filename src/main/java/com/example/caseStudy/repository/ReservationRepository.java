package com.example.caseStudy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.caseStudy.entity.Reservation;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation,Long>{

}
