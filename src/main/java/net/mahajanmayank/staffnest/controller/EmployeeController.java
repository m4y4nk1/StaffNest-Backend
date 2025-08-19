package net.mahajanmayank.staffnest.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import net.mahajanmayank.staffnest.dto.EmployeeDTO;
import net.mahajanmayank.staffnest.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

  private final EmployeeService service;

  @PreAuthorize("hasAnyRole('ADMIN','HR')")
  @PostMapping
  public ResponseEntity<EmployeeDTO> create(@Valid @RequestBody EmployeeDTO dto) {
    return new ResponseEntity<>(service.create(dto), HttpStatus.CREATED);
  }

  @GetMapping("/{id}")
  public EmployeeDTO get(@PathVariable Long id) { return service.get(id); }

  @GetMapping
  public List<EmployeeDTO> list() { return service.list(); }

  @PreAuthorize("hasAnyRole('ADMIN','HR')")
  @PutMapping("/{id}")
  public EmployeeDTO update(@PathVariable Long id, @RequestBody EmployeeDTO dto) {
    return service.update(id, dto);
  }

  @PreAuthorize("hasAnyRole('ADMIN','HR')")
  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id) { service.delete(id); }
}
