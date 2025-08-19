package net.mahajanmayank.staffnest.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import net.mahajanmayank.staffnest.dto.DepartmentDTO;
import net.mahajanmayank.staffnest.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

  private final DepartmentService service;

  @PreAuthorize("hasAnyRole('ADMIN','HR')")
  @PostMapping
  public ResponseEntity<DepartmentDTO> create(@Valid @RequestBody DepartmentDTO dto) {
    return new ResponseEntity<>(service.create(dto), HttpStatus.CREATED);
  }

  @GetMapping("/{id}")
  public DepartmentDTO get(@PathVariable Long id) { return service.get(id); }

  @GetMapping
  public List<DepartmentDTO> list() { return service.list(); }

  @PreAuthorize("hasAnyRole('ADMIN','HR')")
  @PutMapping("/{id}")
  public DepartmentDTO update(@PathVariable Long id, @RequestBody DepartmentDTO dto) {
    return service.update(id, dto);
  }

  @PreAuthorize("hasRole('ADMIN')")
  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id) { service.delete(id); }
}
