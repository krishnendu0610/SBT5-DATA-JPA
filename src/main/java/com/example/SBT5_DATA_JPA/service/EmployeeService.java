package com.example.SBT5_DATA_JPA.service;

import com.example.SBT5_DATA_JPA.entity.Employee;
import com.example.SBT5_DATA_JPA.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    public List<Employee> getAllEmployees(){
        return repo.findAll(); //Select *
    }

    public String addEmployee (Employee emp){
        repo.save(emp); //insert into employee table
        return "Emp Added Successfully";
    }

    public List<Employee> findEmployeesWithSalaryGreaterThan(Double salary) {
        return repo.findEmployeesWithSalaryGreaterThan(salary);
    }

    public List<Employee> findByPagination(int page, int size){
        Pageable pageable = PageRequest.of(page-1,size, Sort.by("salary").descending());

        return  repo.findAll(pageable).getContent();
    }
}
