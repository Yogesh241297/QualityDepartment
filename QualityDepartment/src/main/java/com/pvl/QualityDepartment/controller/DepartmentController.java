package com.pvl.QualityDepartment.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pvl.QualityDepartment.entities.Department;
import com.pvl.QualityDepartment.service.DepartmentService;

@CrossOrigin
@RestController
@RequestMapping("/PranavVikas")
public class DepartmentController {

    @Autowired
    private DepartmentService service;

    // ✅ Add Department
    @PostMapping("/addepartmentdetails")
    public Department addDepartment(@RequestBody Department dept) {
        return service.addDepartment(dept);
    }

    @PutMapping("/update-department/{id}")
    public Department updateDepartment(@PathVariable int id, @RequestBody Department dept) {
        return service.updateDepartment(id, dept);
    }
    


    // ✅ Delete Department
    @DeleteMapping("/delete-department/{id}")
    public String deleteDepartment(@PathVariable int id) {
        return service.deleteDepartment(id);
    }

    // ✅ Get All Departments
    @GetMapping("/getAllDepartments")
    public List<Department> getAllDepartments() {
        return service.getAllDepartments();
    }

    // ✅ Get Particular Department
    @GetMapping("/getparticularDepartment/{id}")
    public Department getDepartmentById(@PathVariable int id) {
        return service.getDepartmentById(id);
    }
}
