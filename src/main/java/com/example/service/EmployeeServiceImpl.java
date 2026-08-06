package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;
import com.example.entity.Employee;
import com.example.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee registerEmployee(Employee employee) {

        if (employeeRepository.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        return employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployee(Integer id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public Optional<Employee> getEmployeeById(Integer id) {
        return employeeRepository.findById(id);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Optional<Employee> login(String email, String password) {

        Optional<Employee> employee = employeeRepository.findByEmail(email);

        if (employee.isPresent()
                && employee.get().getPassword().equals(password)) {

            return employee;
        }

        return Optional.empty();
    }

    @Override
    public boolean existsByEmail(String email) {
        return employeeRepository.existsByEmail(email);
    }
    @Override
    public long getEmployeeCount() {

        return employeeRepository.count();

    }
    
        
    @Override
    public Page<Employee> getEmployeesByPage(int page) {

        Pageable pageable = PageRequest.of(page, 5);

        return employeeRepository.findAll(pageable);
    }
    
    @Override
    public List<Employee> sortEmployees(String field) {

        return employeeRepository.findAll(Sort.by(field));

    }
    
    @Override
    public List<Employee> searchEmployees(String type,
                                          String keyword) {

        switch (type) {

            case "name":
                return employeeRepository.findByNameContainingIgnoreCase(keyword);

            case "department":
                return employeeRepository.findByDepartmentContainingIgnoreCase(keyword);

            case "designation":
                return employeeRepository.findByDesignationContainingIgnoreCase(keyword);

            default:
                return employeeRepository.findAll();
        }
    }
}