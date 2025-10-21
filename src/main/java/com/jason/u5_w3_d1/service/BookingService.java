package com.jason.u5_w3_d1.service;

import com.jason.u5_w3_d1.entities.Booking;
import com.jason.u5_w3_d1.entities.Employee;
import com.jason.u5_w3_d1.entities.Trip;
import com.jason.u5_w3_d1.exceptions.BadRequestException;
import com.jason.u5_w3_d1.exceptions.NotFoundException;
import com.jason.u5_w3_d1.repositories.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private TripService tripService;

    public Booking createBooking(Long tripId, Long employeeId, LocalDate bookingDate, String notes, String preferences) {
        Employee employee = employeeService.findById(employeeId);
        Trip trip = tripService.findById(tripId);


        boolean exists = bookingRepository.existsByEmployeeAndBookingDate(employee, bookingDate);
        if (exists) {
            throw new BadRequestException("Employee already has a booking for this date");
        }

        Booking b = new Booking();
        b.setEmployee(employee);
        b.setTrip(trip);
        b.setBookingDate(bookingDate);
        b.setNotes(notes);
        b.setPreferences(preferences);

        return bookingRepository.save(b);
    }

    public List<Booking> findAll() {
        return bookingRepository.findAll();
    }

    public Booking findById(Long id) {
        return bookingRepository.findById(id).orElseThrow(() -> new NotFoundException("Booking not found"));
    }
}
