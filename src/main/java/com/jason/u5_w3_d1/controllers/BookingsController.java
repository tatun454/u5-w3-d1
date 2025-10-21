package com.jason.u5_w3_d1.controllers;

import com.jason.u5_w3_d1.entities.Booking;
import com.jason.u5_w3_d1.payloads.booking.NewBookingPayload;
import com.jason.u5_w3_d1.payloads.booking.NewBookingResponseDTO;
import com.jason.u5_w3_d1.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingsController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("")
    @ResponseStatus(HttpStatus.CREATED)
    public NewBookingResponseDTO createBooking(@RequestBody @Valid NewBookingPayload body) {
        Booking b = bookingService.createBooking(body.getTripId(), body.getEmployeeId(), body.getBookingDate(), body.getNotes(), body.getPreferences());
        return new NewBookingResponseDTO(b.getId());
    }

    @GetMapping("")
    public List<Booking> getAll() {
        return bookingService.findAll();
    }

}
