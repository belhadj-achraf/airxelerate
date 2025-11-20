package com.axlab.airxelerate.airline.flights.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.axlab.airxelerate.airline.flights.dto.AuthRequest;
import com.axlab.airxelerate.airline.flights.dto.AuthResponse;
import com.axlab.airxelerate.airline.flights.security.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class AuthServiceTest {

    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private AuthService authService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAuthenticateSuccess() {
        AuthRequest request = new AuthRequest("admin", "admin123");

        when(jwtUtil.generateToken("admin", "ADMIN")).thenReturn("mock-token");

        AuthResponse response = authService.authenticate(request);

        assertNotNull(response);
        assertEquals("mock-token", response.getToken());
        assertEquals("admin", response.getUsername());
        assertEquals("ADMIN", response.getRole());
        assertEquals("Authentication successful", response.getMessage());

        verify(jwtUtil).generateToken("admin", "ADMIN");
    }

    @Test
    void testAuthenticateInvalidPassword() {
        AuthRequest request = new AuthRequest("admin", "wrongpass");

        assertThrows(RuntimeException.class, () -> authService.authenticate(request));
    }

    @Test
    void testAuthenticateUserNotFound() {
        AuthRequest request = new AuthRequest("unknown", "pass");

        assertThrows(RuntimeException.class, () -> authService.authenticate(request));
    }
}
