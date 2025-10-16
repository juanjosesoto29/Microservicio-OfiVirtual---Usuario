package com.ofivirtual.usuarios_servicio.users;

import com.ofivirtual.usuarios_servicio.dto.AuthDto.UserDto;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/users")
public class UserController {
  private final UserRepository repo;
  public UserController(UserRepository repo){ this.repo = repo; }

  @GetMapping("/me")
  public UserDto me(@AuthenticationPrincipal User principal){
    var u = repo.findByEmail(principal.getUsername()).orElseThrow();
    return new UserDto(u.getId(), u.getNombreCompleto(), u.getEmail(), u.getTelefono());
  }
}