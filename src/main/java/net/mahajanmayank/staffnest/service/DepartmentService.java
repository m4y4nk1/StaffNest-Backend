package net.mahajanmayank.staffnest.service;

import net.mahajanmayank.staffnest.dto.DepartmentDTO;
import java.util.List;

public interface DepartmentService {
  DepartmentDTO create(DepartmentDTO dto);
  DepartmentDTO get(Long id);
  List<DepartmentDTO> list();
  DepartmentDTO update(Long id, DepartmentDTO dto);
  void delete(Long id);
}
