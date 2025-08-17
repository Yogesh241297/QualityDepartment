package com.pvl.QualityDepartment.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pvl.QualityDepartment.dao.EmployeeDao;
import com.pvl.QualityDepartment.entities.Employee;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeDao dao;

    // Add new Employee
    public Employee addEmployee(Employee emp) {
        return dao.save(emp);
    }

    // Update Employee
    public Employee updateEmployee(Employee emp) {
        return dao.update(emp);
    }

    // Delete Employee
    public String deleteEmployee(int id) {
        return dao.delete(id);
    }

    // Get all Employees
    public List<Employee> getAllEmployees() {
        return dao.getAll();
    }

    // Get Employee by ID
    public Employee getEmployeeById(int id) {
        return dao.getById(id);
    }
}
