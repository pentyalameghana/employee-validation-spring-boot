package com.employee.validation.service;

import org.springframework.stereotype.Service;

import com.employee.validation.dto.EmployeeDTO;
import com.employee.validation.entity.Employee;
import com.employee.validation.exception.DuplicateEmailException;
import com.employee.validation.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee saveEmployee(EmployeeDTO dto) {

        if (repository.existsByEmail(dto.getEmail())) {
            throw new DuplicateEmailException("Email already exists");
        }

        Employee employee = new Employee(dto.getName(), dto.getEmail());

        return repository.save(employee);
    }
}