package com.pvl.QualityDepartment.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pvl.QualityDepartment.dao.ProjectDao;
import com.pvl.QualityDepartment.entities.Project;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ProjectService {

    @Autowired
    private ProjectDao dao;  // <-- properly autowired

    // Add or save project
    public Project addProject(Project p) {
        return dao.save(p);
    }

    // Get all projects
    public List<Project> getProjects() {
        return dao.getAll();  // <-- call non-static DAO method
    }

    // Get project by ID
    public Project getProjectById(int id) {
        return dao.getById(id);
    }

    // Update project
    public Project updateProject(Project p) {
        return dao.update(p);
    }

    // Delete project
    public String deleteProject(int id) {
        return dao.delete(id);
    }

    // Optional: alias for getProjects()
    public List<Project> getAllProjects() {
        return dao.getAll();
    }
}
