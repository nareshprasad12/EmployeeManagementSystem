package com.example.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    boolean existsByEmail(String email);

    Optional<Employee> findByEmail(String email);

    // Search
    List<Employee> findByNameContainingIgnoreCase(String name);

    List<Employee> findByDepartmentContainingIgnoreCase(String department);

    List<Employee> findByDesignationContainingIgnoreCase(String designation);

    // Optional methods
    List<Employee> findBySalaryGreaterThan(Double salary);

    List<Employee> findByDepartmentAndDesignation(String department,
                                                  String designation);

}