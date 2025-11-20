package com.axlab.airxelerate.airline.flights.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FlightRequest {

    @NotBlank(message = "Carrier code is required")
    @Pattern(regexp = "^[A-Z]{2}$", message = "Carrier code must be 2 uppercase letters")
    private String carrierCode;

    @NotBlank(message = "Flight number is required")
    @Pattern(regexp = "^\\d{4}$", message = "Flight number must be 4 digits")
    private String flightNumber;

    @NotNull(message = "Flight date is required")
    private LocalDate flightDate;

    @NotBlank(message = "Origin is required")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Origin must be 3 uppercase letters")
    private String origin;

    @NotBlank(message = "Destination is required")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Destination must be 3 uppercase letters")
    private String destination;
}