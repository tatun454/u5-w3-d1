package com.jason.u5_w3_d1.payloads.trips;

import com.jason.u5_w3_d1.entities.TripStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class NewTripPayload {

    @NotBlank
    private String destination;

    @NotNull
    private LocalDate date;

    @NotNull
    private TripStatus status;
}

