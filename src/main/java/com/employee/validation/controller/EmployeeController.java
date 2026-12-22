package com.employee.validation.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.validation.dto.EmployeeDTO;
import com.employee.validation.entity.Employee;
import com.employee.validation.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(
            @Valid @RequestBody EmployeeDTO dto) {

        Employee employee = service.saveEmployee(dto);

        return ResponseEntity
                .created(URI.create("/api/employees/" + employee.getId()))
                .body(employee);
    }
}