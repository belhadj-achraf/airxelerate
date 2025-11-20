package com.axlab.airxelerate.airline.flights.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.axlab.airxelerate.airline.flights.dto.FlightRequest;
import com.axlab.airxelerate.airline.flights.dto.FlightResponse;
import com.axlab.airxelerate.airline.flights.entity.Flight;
import com.axlab.airxelerate.airline.flights.repository.FlightRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.*;

class FlightServiceTest {

    @Mock
    private FlightRepository flightRepository;

    @InjectMocks
    private FlightService flightService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddFlight() {
        FlightRequest request = new FlightRequest(
                "AT",
                "1234",
                LocalDate.of(2025, 1, 10),
                "CMN",
                "CDG"
        );

        Flight flight = new Flight();
        flight.setId(1L);
        flight.setCarrierCode("AT");
        flight.setFlightNumber("1234");
        flight.setFlightDate(LocalDate.of(2025, 1, 10));
        flight.setOrigin("CMN");
        flight.setDestination("CDG");

        when(flightRepository.save(any(Flight.class))).thenReturn(flight);

        FlightResponse response = flightService.addFlight(request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("AT", response.getCarrierCode());
        assertEquals("1234", response.getFlightNumber());
        assertEquals("CMN", response.getOrigin());
        assertEquals("CDG", response.getDestination());

        verify(flightRepository).save(any(Flight.class));
    }

    @Test
    void testGetFlightByIdSuccess() {
        Flight flight = new Flight();
        flight.setId(1L);
        flight.setCarrierCode("AT");

        when(flightRepository.findById(1L)).thenReturn(Optional.of(flight));

        FlightResponse response = flightService.getFlightById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        verify(flightRepository).findById(1L);
    }

    @Test
    void testGetFlightByIdNotFound() {
        when(flightRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> flightService.getFlightById(1L));

        assertEquals("Flight not found with id: 1", ex.getMessage());
    }

    @Test
    void testGetAllFlights() {
        Flight f1 = new Flight();
        f1.setId(1L);
        f1.setCarrierCode("AT");

        Flight f2 = new Flight();
        f2.setId(2L);
        f2.setCarrierCode("LH");

        when(flightRepository.findAll()).thenReturn(Arrays.asList(f1, f2));

        List<FlightResponse> result = flightService.getAllFlights();

        assertEquals(2, result.size());
        verify(flightRepository).findAll();
    }

    @Test
    void testDeleteFlightSuccess() {
        when(flightRepository.existsById(1L)).thenReturn(true);

        flightService.deleteFlight(1L);

        verify(flightRepository).deleteById(1L);
    }

    @Test
    void testDeleteFlightNotFound() {
        when(flightRepository.existsById(1L)).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> flightService.deleteFlight(1L));

        assertEquals("Flight not found with id: 1", ex.getMessage());
    }
}

