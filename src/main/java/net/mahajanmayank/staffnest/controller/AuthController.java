package net.mahajanmayank.staffnest.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import net.mahajanmayank.staffnest.dto.*;
import net.mahajanmayank.staffnest.model.Role;
import net.mahajanmayank.staffnest.model.User;
import net.mahajanmayank.staffnest.repository.UserRepository;
import net.mahajanmayank.staffnest.security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthenticationManager authManager;
  private final UserRepository userRepo;
  private final PasswordEncoder passwordEncoder;
  private final JwtService jwtService;

  @PostMapping("/register")
  public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest req) {
    if (userRepo.existsByUsername(req.getUsername())) {
      return ResponseEntity.badRequest().body(AuthResponse.builder().token("USER_EXISTS").build());
    }
    Role role = req.getRole() == null ? Role.EMPLOYEE : req.getRole();
    User user = User.builder()
        .username(req.getUsername())
        .password(passwordEncoder.encode(req.getPassword()))
        .role(role)
        .build();
    userRepo.save(user);
    String token = jwtService.generateToken(user.getUsername(), user.getRole().name());
    return ResponseEntity.ok(AuthResponse.builder().token(token).role(role.name()).build());
  }

  @PostMapping("/login")
  public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
    authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
    User user = userRepo.findByUsername(req.getUsername()).orElseThrow();
    String token = jwtService.generateToken(user.getUsername(), user.getRole().name());
    return ResponseEntity.ok(AuthResponse.builder().token(token).role(user.getRole().name()).build());
  }
}
