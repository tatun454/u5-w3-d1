package com.jason.u5_w3_d1.repositories;

import com.jason.u5_w3_d1.entities.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {
    List<Trip> findByDestinationContainingIgnoreCase(String destination);
    List<Trip> findByDate(LocalDate date);
}
