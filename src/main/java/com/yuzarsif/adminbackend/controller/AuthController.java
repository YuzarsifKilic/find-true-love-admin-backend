package com.yuzarsif.adminbackend.controller;

import com.yuzarsif.adminbackend.repository.AuthRepository;
import com.yuzarsif.adminbackend.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthRepository authRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        return authRepository.findAdminByEmail(request.email())
                .filter(admin -> passwordEncoder.matches(request.password(), admin.password()))
                .map(admin -> {
                    String token = jwtService.generateToken(admin.email(), admin.role());
                    return ResponseEntity.ok(Map.of(
                            "token", token,
                            "email", admin.email(),
                            "role", admin.role()));
                })
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("error", "Invalid credentials or not an admin")));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Admin Backend is running");
    }

    record LoginRequest(String email, String password) {
    }
}
