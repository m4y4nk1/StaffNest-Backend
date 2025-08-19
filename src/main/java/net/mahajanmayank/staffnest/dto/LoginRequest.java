package net.mahajanmayank.staffnest.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import net.mahajanmayank.staffnest.model.Role;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
class LoginRequest {
  @Email @NotBlank private String username;
  @NotBlank private String password;
}

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
class RegisterRequest {
  @Email @NotBlank private String username;
  @NotBlank private String password;
  private Role role; // default EMPLOYEE if null
}

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
class AuthResponse {
  private String token;
  private String role;
}
