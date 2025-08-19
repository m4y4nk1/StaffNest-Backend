package net.mahajanmayank.staffnest.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Entity
public class Employee {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String fullName;

  @Column(nullable = false, unique = true)
  private String email;

  private String phone;
  private LocalDate dateOfJoining;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  private Department department;
}
