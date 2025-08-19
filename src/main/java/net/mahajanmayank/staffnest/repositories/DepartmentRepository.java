package net.mahajanmayank.staffnest.repositories;

import net.mahajanmayank.staffnest.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {}
public interface EmployeeRepository extends JpaRepository<Employee, Long> {}
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {}
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {}
