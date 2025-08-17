package com.pvl.QualityDepartment.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pvl.QualityDepartment.entities.Employee;
import com.pvl.QualityDepartment.service.EmployeeService;

@CrossOrigin
@RestController
@RequestMapping("/PranavVikas")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // ✅ Add Employee
    @PostMapping("/addemployee")
    public Employee addEmployee(@RequestBody Employee emp) {
        return service.addEmployee(emp);
    }

    // ✅ Update Employee
    @PutMapping("/updateemployee")
    public Employee updateEmployee(@RequestBody Employee emp) {
        return service.updateEmployee(emp);
    }

    // ✅ Delete Employee
    @DeleteMapping("/deleteemployee/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return service.deleteEmployee(id);
    }

    // ✅ Get All Employees
    @GetMapping("/getAllEmployees")
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

    // ✅ Get Particular Employee
    @GetMapping("/getparticularEmp/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        return service.getEmployeeById(id);
    }
}
