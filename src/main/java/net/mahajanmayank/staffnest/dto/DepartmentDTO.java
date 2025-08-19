package net.mahajanmayank.staffnest.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class DepartmentDTO {
  private Long id;
  private String name;
  private String description;
}
