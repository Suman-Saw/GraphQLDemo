package com.graphql.graphqldemo.controller;

import com.graphql.graphqldemo.entity.Employee;
import com.graphql.graphqldemo.service.EmployeeService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class EmployeeGraphQLController {

    private final EmployeeService employeeService;

    public EmployeeGraphQLController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @QueryMapping
    public Employee getEmployee(@Argument int id) {
        return employeeService.getEmployee(id);
    }

    @MutationMapping
    public Employee createEmployee(@Argument Employee employee) {
        return employeeService.createEmployee(employee);
    }
}
