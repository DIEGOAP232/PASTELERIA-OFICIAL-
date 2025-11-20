package com.esencia.backend.infrastructure.web;

import com.esencia.backend.application.service.AuthService;
import com.esencia.backend.domain.dto.LoginRequestDTO;
import com.esencia.backend.domain.dto.LoginResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequest) {
        LoginResponseDTO response = authService.login(loginRequest.getEmail(), loginRequest.getContrasena());
        return ResponseEntity.ok(response);
    }
}