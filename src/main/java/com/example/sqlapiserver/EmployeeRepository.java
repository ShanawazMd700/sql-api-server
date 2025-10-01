package com.example.sqlapiserver;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EmployeeRepository extends JpaRepository<Employees, String> {
    
    @Query(value ="SELECT a.emp_id, a.emp_name, a.emp_dept, a.emp_cost " +
            "FROM employees a " +
            "INNER JOIN ( " +
            "    SELECT emp_id, MAX(emp_cost) as cost " +
            "    FROM employees " +
            "    GROUP BY emp_id " +
            ") b ON a.emp_id = b.emp_id AND a.emp_cost = b.cost limit 1;", 
            nativeQuery = true )
    List<Employees> findTopSalaryEmployee();
}