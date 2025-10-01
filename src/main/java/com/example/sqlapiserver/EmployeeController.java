package com.example.sqlapiserver;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.*;
import java.util.List;

@RestController

public class EmployeeController {

    @Autowired
    private EmployeeRepository repository;

    @GetMapping("/employees")
    public List<Employees> getAll() {
        return repository.findAll();
    }
    @GetMapping("/getTopSalaryRecord")
    public List<Employees> findTopSalaryEmployee() {
        return repository.findTopSalaryEmployee();
    }
 //  PUT: Update employee by ID 
    @PutMapping("/employees/{id}")
    public Employees updateEmployee(@PathVariable String id, @RequestBody Employees updatedEmployee) {
        return repository.findById(id).map(employee -> {
            employee.setEmp_name(updatedEmployee.getEmp_name());
            employee.setEmp_cost(updatedEmployee.getEmp_cost());
            employee.setEmp_dept(updatedEmployee.getEmp_dept());
            return repository.save(employee);   // JPA handles update
        }).orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }
 // ✅ POST: Create a new employee
    @PostMapping("/addemployees")
    public Employees createEmployee(@RequestBody Employees newEmployee) {
        return repository.save(newEmployee);
    }
    @PostMapping("/employees/upload")
    public String uploadCSV(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return "Please upload a valid CSV file!";
        }
        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String line;
            // Skip header if present
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data.length >= 4) {
                    Employees emp = new Employees();
                    emp.setEmp_id(data[0].trim());
                    emp.setEmp_name(data[1].trim());
                    emp.setEmp_dept(data[2].trim());
                    emp.setEmp_cost(Double.parseDouble(data[3].trim()));

                    repository.save(emp);
                }
            }
            return "Employee details uploaded successfully!";
        } catch (Exception e) {
            return "Error while processing file: " + e.getMessage();
        }
    }


    
}