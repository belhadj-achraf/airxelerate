package com.axlab.airxelerate.airline.flights.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FlightResponse {

    private Long id;
    private String carrierCode;
    private String flightNumber;
    private LocalDate flightDate;
    private String origin;
    private String destination;
}
