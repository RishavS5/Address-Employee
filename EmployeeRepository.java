package com.EmployeeService.EmployeeService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.EmployeeService.EmployeeService.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

}
