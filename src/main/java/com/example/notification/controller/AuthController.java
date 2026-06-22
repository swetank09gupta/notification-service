package com.example.notification.controller;

import com.example.notification.dto.request.LoginRequest;
import com.example.notification.dto.request.RegisterPlatformAdminRequest;
import com.example.notification.dto.response.AuthResponse;
import com.example.notification.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest req) {
        return authService.login(req);
    }

    @PostMapping("/platform-admin/register")
    @ResponseStatus(HttpStatus.CREATED)
    public void registerPlatformAdmin(@Valid @RequestBody RegisterPlatformAdminRequest req) {
        authService.registerPlatformAdmin(req);
    }
}
