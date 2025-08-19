package net.mahajanmayank.staffnest.dto;

import lombok.*;
import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EmployeeDTO {
  private Long id;
  private String fullName;
  private String email;
  private String phone;
  private LocalDate dateOfJoining;
  private Long departmentId;
  private String departmentName;
}
