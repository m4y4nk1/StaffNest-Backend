package net.mahajanmayank.staffnest.service.impl;

import lombok.RequiredArgsConstructor;
import net.mahajanmayank.staffnest.dto.DepartmentDTO;
import net.mahajanmayank.staffnest.exception.NotFoundException;
import net.mahajanmayank.staffnest.mapper.EntityMapper;
import net.mahajanmayank.staffnest.model.Department;
import net.mahajanmayank.staffnest.repository.DepartmentRepository;
import net.mahajanmayank.staffnest.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service @RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
  private final DepartmentRepository repo;

  @Override public DepartmentDTO create(DepartmentDTO dto) {
    Department saved = repo.save(EntityMapper.toEntity(dto));
    return EntityMapper.toDto(saved);
  }
  @Override public DepartmentDTO get(Long id) {
    return EntityMapper.toDto(repo.findById(id).orElseThrow(() ->
        new NotFoundException("Department not found: " + id)));
  }
  @Override public List<DepartmentDTO> list() {
    return repo.findAll().stream().map(EntityMapper::toDto).toList();
  }
  @Override public DepartmentDTO update(Long id, DepartmentDTO dto) {
    Department d = repo.findById(id).orElseThrow(() ->
        new NotFoundException("Department not found: " + id));
    d.setName(dto.getName()); d.setDescription(dto.getDescription());
    return EntityMapper.toDto(repo.save(d));
  }
  @Override public void delete(Long id) { repo.deleteById(id); }
}
