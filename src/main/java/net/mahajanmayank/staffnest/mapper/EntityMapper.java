package net.mahajanmayank.staffnest.mapper;

import net.mahajanmayank.staffnest.dto.DepartmentDTO;
import net.mahajanmayank.staffnest.dto.EmployeeDTO;
import net.mahajanmayank.staffnest.model.Department;
import net.mahajanmayank.staffnest.model.Employee;

public class EntityMapper {

  public static DepartmentDTO toDto(Department d) {
    if (d == null) return null;
    return DepartmentDTO.builder()
        .id(d.getId()).name(d.getName()).description(d.getDescription()).build();
  }

  public static Department toEntity(DepartmentDTO dto) {
    if (dto == null) return null;
    return Department.builder()
        .id(dto.getId()).name(dto.getName()).description(dto.getDescription()).build();
  }

  public static EmployeeDTO toDto(Employee e) {
    if (e == null) return null;
    return EmployeeDTO.builder()
        .id(e.getId())
        .fullName(e.getFullName())
        .email(e.getEmail())
        .phone(e.getPhone())
        .dateOfJoining(e.getDateOfJoining())
        .departmentId(e.getDepartment() != null ? e.getDepartment().getId() : null)
        .departmentName(e.getDepartment() != null ? e.getDepartment().getName() : null)
        .build();
  }
}
