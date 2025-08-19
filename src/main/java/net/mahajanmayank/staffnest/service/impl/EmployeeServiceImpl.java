package net.mahajanmayank.staffnest.service.impl;

import lombok.RequiredArgsConstructor;
import net.mahajanmayank.staffnest.dto.EmployeeDTO;
import net.mahajanmayank.staffnest.exception.NotFoundException;
import net.mahajanmayank.staffnest.mapper.EntityMapper;
import net.mahajanmayank.staffnest.model.Department;
import net.mahajanmayank.staffnest.model.Employee;
import net.mahajanmayank.staffnest.repository.DepartmentRepository;
import net.mahajanmayank.staffnest.repository.EmployeeRepository;
import net.mahajanmayank.staffnest.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service @RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
  private final EmployeeRepository employeeRepo;
  private final DepartmentRepository departmentRepo;

  @Override public EmployeeDTO create(EmployeeDTO dto) {
    Department dept = departmentRepo.findById(dto.getDepartmentId())
        .orElseThrow(() -> new NotFoundException("Department not found: " + dto.getDepartmentId()));
    Employee e = Employee.builder()
        .fullName(dto.getFullName())
        .email(dto.getEmail())
        .phone(dto.getPhone())
        .dateOfJoining(dto.getDateOfJoining())
        .department(dept)
        .build();
    return EntityMapper.toDto(employeeRepo.save(e));
  }

  @Override public EmployeeDTO get(Long id) {
    return EntityMapper.toDto(employeeRepo.findById(id)
        .orElseThrow(() -> new NotFoundException("Employee not found: " + id)));
  }

  @Override public List<EmployeeDTO> list() {
    return employeeRepo.findAll().stream().map(EntityMapper::toDto).toList();
  }

  @Override public EmployeeDTO update(Long id, EmployeeDTO dto) {
    Employee e = employeeRepo.findById(id)
        .orElseThrow(() -> new NotFoundException("Employee not found: " + id));
    if (dto.getDepartmentId() != null) {
      e.setDepartment(departmentRepo.findById(dto.getDepartmentId())
          .orElseThrow(() -> new NotFoundException("Department not found: " + dto.getDepartmentId())));
    }
    if (dto.getFullName() != null) e.setFullName(dto.getFullName());
    if (dto.getEmail() != null) e.setEmail(dto.getEmail());
    if (dto.getPhone() != null) e.setPhone(dto.getPhone());
    if (dto.getDateOfJoining() != null) e.setDateOfJoining(dto.getDateOfJoining());
    return EntityMapper.toDto(employeeRepo.save(e));
  }

  @Override public void delete(Long id) { employeeRepo.deleteById(id); }
}
