package net.mahajanmayank.staffnest.service;

import net.mahajanmayank.staffnest.dto.EmployeeDTO;
import java.util.List;

public interface EmployeeService {
  EmployeeDTO create(EmployeeDTO dto);
  EmployeeDTO get(Long id);
  List<EmployeeDTO> list();
  EmployeeDTO update(Long id, EmployeeDTO dto);
  void delete(Long id);
}
