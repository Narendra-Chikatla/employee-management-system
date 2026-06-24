package com.codewedo.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.codewedo.employee.entity.Employee;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByDepartment(String department);
}