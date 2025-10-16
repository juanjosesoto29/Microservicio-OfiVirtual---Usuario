package com.ofivirtual.usuarios_servicio.auth;

import com.ofivirtual.usuarios_servicio.dto.AuthDto.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/auth")
public class AuthController {
  private final AuthService service;
  public AuthController(AuthService service){ this.service = service; }

  @PostMapping("/register")
  public ResponseEntity<UserDto> register(@Valid @RequestBody RegisterRequest r){
    return ResponseEntity.ok(service.register(r));
  }

  @PostMapping("/login")
  public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest r){
    return ResponseEntity.ok(service.login(r));
  }
}

