package com.example.SBT5_DATA_JPA.controller;

import com.example.SBT5_DATA_JPA.entity.Employee;
import com.example.SBT5_DATA_JPA.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping("/employees")
    public List<Employee> getAllEmployees(){
        return service.getAllEmployees();
    }

    @PostMapping("employees")
    public String addEmployee(@RequestBody Employee emp){
        return service.addEmployee(emp);
    }

    @GetMapping("/employees/salary/{salary}")
    public List<Employee> getEmployeesWithSalaryGreaterThan(@PathVariable Double salary) {
        return service.findEmployeesWithSalaryGreaterThan(salary);
    }

    @GetMapping("/employees/page/{page}/size/{size}")
    public List<Employee> getEmployeesByPagination(@PathVariable int page, @PathVariable int size) {
        return service.findByPagination(page,size);
    }

}
