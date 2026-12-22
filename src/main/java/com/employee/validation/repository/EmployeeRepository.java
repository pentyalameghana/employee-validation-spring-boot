package com.employee.validation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.validation.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

}