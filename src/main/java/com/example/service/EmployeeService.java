package com.example.service;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import com.example.entity.Employee;

public interface EmployeeService {

    Employee registerEmployee(Employee employee);

    Employee updateEmployee(Employee employee);

    void deleteEmployee(Integer id);

    Optional<Employee> getEmployeeById(Integer id);

    List<Employee> getAllEmployees();

    Optional<Employee> login(String email, String password);

    boolean existsByEmail(String email);
    
    long getEmployeeCount();
    List<Employee> searchEmployees(String type,
            String keyword);
   

    Page<Employee> getEmployeesByPage(int page);
    
    List<Employee> sortEmployees(String field);
}