package com.example.sqlapiserver;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class BaseEmployee {
    @Id
    private String emp_id;
    private String emp_name;
    private double emp_cost;
    private String emp_dept;

    // Getters & Setters
    public String getEmp_id() { return emp_id; }
    public void setEmp_id(String emp_id) { this.emp_id = emp_id; }
    public String getEmp_name() { return emp_name; }
    public void setEmp_name(String emp_name) { this.emp_name = emp_name; }
    public double getEmp_cost() { return emp_cost; }
    public void setEmp_cost(double emp_cost) { this.emp_cost = emp_cost; }
    public String getEmp_dept() { return emp_dept; }
    public void setEmp_dept(String emp_dept) { this.emp_dept = emp_dept; }
}
