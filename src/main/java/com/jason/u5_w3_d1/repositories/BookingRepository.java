package com.jason.u5_w3_d1.repositories;

import com.jason.u5_w3_d1.entities.Booking;
import com.jason.u5_w3_d1.entities.Employee;
import com.jason.u5_w3_d1.entities.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByEmployee(Employee employee);
    List<Booking> findByTrip(Trip trip);
    boolean existsByEmployeeAndBookingDate(Employee employee, LocalDate bookingDate);
}
