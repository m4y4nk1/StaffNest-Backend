package net.mahajanmayank.staffnest.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Entity
public class Attendance {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  private Employee employee;

  @Column(nullable = false)
  private LocalDate date;

  @Column(nullable = false)
  private String status; // PRESENT / ABSENT / HALF_DAY

  private LocalTime checkIn;
  private LocalTime checkOut;
}
