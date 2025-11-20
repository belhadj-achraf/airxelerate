package com.axlab.airxelerate.airline.flights.service;

import com.axlab.airxelerate.airline.flights.dto.AuthRequest;
import com.axlab.airxelerate.airline.flights.dto.AuthResponse;
import com.axlab.airxelerate.airline.flights.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private JwtUtil jwtUtil;

    private static final Map<String, UserCredentials> users = new HashMap<>();

    static {
        users.put("admin", new UserCredentials("admin", "admin123", "ADMIN"));
        users.put("user", new UserCredentials("user", "user123", "USER"));
    }

    public AuthResponse authenticate(AuthRequest request) {
        UserCredentials credentials = users.get(request.getUsername());

        if (credentials == null || !credentials.password.equals(request.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }

        String token = jwtUtil.generateToken(credentials.username, credentials.role);

        return new AuthResponse(token, credentials.username, credentials.role);
    }

    private static class UserCredentials {
        String username;
        String password;
        String role;

        UserCredentials(String username, String password, String role) {
            this.username = username;
            this.password = password;
            this.role = role;
        }
    }
}
