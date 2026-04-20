package com.graphql.graphqldemo.service;

import com.graphql.graphqldemo.entity.Employee;
import com.graphql.graphqldemo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee createEmployee(Employee employee) {
        Optional<Employee> employee1 = repository.findById(employee.getId());
        if (employee1.isEmpty()) {
            return repository.save(employee);
        }
        return null;
    }

    public Employee getEmployee(int id) {
        return repository.findById(id).orElseThrow();
    }
}
