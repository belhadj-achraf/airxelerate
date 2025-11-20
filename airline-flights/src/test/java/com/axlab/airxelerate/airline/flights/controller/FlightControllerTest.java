package com.axlab.airxelerate.airline.flights.controller;

import com.axlab.airxelerate.airline.flights.dto.FlightRequest;
import com.axlab.airxelerate.airline.flights.dto.FlightResponse;
import com.axlab.airxelerate.airline.flights.security.JwtAuthenticationFilter;
import com.axlab.airxelerate.airline.flights.security.SecurityConfig;
import com.axlab.airxelerate.airline.flights.service.FlightService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        controllers = FlightController.class,
        excludeFilters = {
                @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = JwtAuthenticationFilter.class),
                @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = SecurityConfig.class)
        }
)
@AutoConfigureMockMvc(addFilters = false)
class FlightControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FlightService flightService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddFlightValidRequest() throws Exception {
        FlightRequest request = new FlightRequest();
        request.setCarrierCode("AT");
        request.setFlightNumber("1234");
        request.setFlightDate(LocalDate.of(2025, 12, 1));
        request.setOrigin("CMN");
        request.setDestination("CDG");

        FlightResponse response = new FlightResponse(1L, "AT", "1234",
                LocalDate.of(2025, 12, 1), "CMN", "CDG");

        when(flightService.addFlight(any(FlightRequest.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/flights")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.carrierCode").value("AT"))
                .andExpect(jsonPath("$.flightNumber").value("1234"))
                .andExpect(jsonPath("$.flightDate").value("2025-12-01"))
                .andExpect(jsonPath("$.origin").value("CMN"))
                .andExpect(jsonPath("$.destination").value("CDG"));
    }


    @Test
    void testGetFlightByIdSuccess() throws Exception {

        FlightResponse response = new FlightResponse(1L, "AT", "1234",
                LocalDate.of(2025, 12, 1), "CMN", "CDG");

        when(flightService.getFlightById(1L))
                .thenReturn(response);

        mockMvc.perform(get("/api/flights/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.carrierCode").value("AT"));
    }

    @Test
    void testGetAllFlights() throws Exception {

        List<FlightResponse> flights = List.of(
                new FlightResponse(1L, "AT", "1234",
                        LocalDate.of(2025, 12, 1), "CMN", "CDG"),
                new FlightResponse(2L, "AJ", "1111",
                        LocalDate.of(2025, 1, 12), "GFN", "ASD")
        );

        when(flightService.getAllFlights())
                .thenReturn(flights);

        mockMvc.perform(get("/api/flights"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));
    }

    @Test
    void testDeleteFlightSuccess() throws Exception {

        doNothing().when(flightService).deleteFlight(1L);

        mockMvc.perform(delete("/api/flights/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Flight deleted successfully"));
    }
}

