package pe.edu.senati.citas_gerente_api.auth.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.senati.citas_gerente_api.auth.dto.LoginRequest;
import pe.edu.senati.citas_gerente_api.auth.dto.LoginResponse;
import pe.edu.senati.citas_gerente_api.auth.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}