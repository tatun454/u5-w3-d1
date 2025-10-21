package com.jason.u5_w3_d1.controllers;

import com.jason.u5_w3_d1.payloads.auth.LoginDTO;
import com.jason.u5_w3_d1.payloads.auth.LoginResponseDTO;
import com.jason.u5_w3_d1.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginDTO body) {
        String token = authService.authenticate(body.getEmail(), body.getPassword());
        return ResponseEntity.ok(new LoginResponseDTO(token));
    }
}

