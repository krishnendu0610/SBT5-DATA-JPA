package com.example.SBT5_DATA_JPA.repository;

import com.example.SBT5_DATA_JPA.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeRepository extends JpaRepository <Employee,Long> {

    //Rule: findBy + Property + Condition
    List<Employee> findByName(String empName);

    //Get Highest Salary Employee
    Employee findFirstByOrderBySalaryDesc();


    //JPQL
    @Query("SELECT e FROM Employee e where e.department =: dept")
    List<Employee> findByDepartment(@Param("dept") String department);

    //Native Query
    @Query(value = "SELECT * FROM employees where salary > :sal", nativeQuery = true)
    List<Employee> findEmployeesWithSalaryGreaterThan(@Param("sal") Double salary);

    @NativeQuery(value = "SELECT * FROM employees WHERE name = :name")
    List<Employee> findEmployeesByNameContains(@Param("name") String name);

    // Paging and Sorting
    Page<Employee> findAll(Pageable pageable);





}
