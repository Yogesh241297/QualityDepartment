package com.pvl.QualityDepartment.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pvl.QualityDepartment.entities.Project;
import com.pvl.QualityDepartment.service.ProjectService;

@CrossOrigin
@RestController
@RequestMapping("/PranavVikas")
public class ProjectController {

    @Autowired
    private ProjectService service;

    // ✅ Add Project
    @PostMapping("/addprojects")
    public Project addProject(@RequestBody Project project) {
        return service.addProject(project);
    }

    // ✅ Update Project
    @PutMapping("/updateproject")
    public Project updateProject(@RequestBody Project project) {
        return service.updateProject(project);
    }

    // ✅ Delete Project
    @DeleteMapping("/deleteproject/{id}")
    public String deleteProject(@PathVariable int id) {
        return service.deleteProject(id);
    }

    // ✅ Get All Projects
    @GetMapping("/getAllprojects")
    public List<Project> getAllProjects() {
        return service.getAllProjects();
    }

    // ✅ Get Particular Project
    @GetMapping("/getparticularproject/{id}")
    public Project getProjectById(@PathVariable int id) {
        return service.getProjectById(id);
    }
}
