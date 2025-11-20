package com.axlab.airxelerate.airline.flights.service;

import com.axlab.airxelerate.airline.flights.dto.FlightRequest;
import com.axlab.airxelerate.airline.flights.dto.FlightResponse;
import com.axlab.airxelerate.airline.flights.entity.Flight;
import com.axlab.airxelerate.airline.flights.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightService {

    @Autowired
    private FlightRepository flightRepository;

    public FlightResponse addFlight(FlightRequest request) {
        Flight flight = new Flight();
        flight.setCarrierCode(request.getCarrierCode());
        flight.setFlightNumber(request.getFlightNumber());
        flight.setFlightDate(request.getFlightDate());
        flight.setOrigin(request.getOrigin());
        flight.setDestination(request.getDestination());

        Flight savedFlight = flightRepository.save(flight);
        return mapToResponse(savedFlight);
    }

    public FlightResponse getFlightById(Long id) {
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found with id: " + id));
        return mapToResponse(flight);
    }

    public List<FlightResponse> getAllFlights() {
        return flightRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public void deleteFlight(Long id) {
        if (!flightRepository.existsById(id)) {
            throw new RuntimeException("Flight not found with id: " + id);
        }
        flightRepository.deleteById(id);
    }

    private FlightResponse mapToResponse(Flight flight) {
        return new FlightResponse(
                flight.getId(),
                flight.getCarrierCode(),
                flight.getFlightNumber(),
                flight.getFlightDate(),
                flight.getOrigin(),
                flight.getDestination()
        );
    }
}

