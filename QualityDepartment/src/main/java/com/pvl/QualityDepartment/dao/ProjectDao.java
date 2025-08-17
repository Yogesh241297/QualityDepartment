package com.pvl.QualityDepartment.dao;

import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import com.pvl.QualityDepartment.entities.Project;
import java.util.List;

@Repository
@Transactional
public class ProjectDao {

    @Autowired
    private EntityManager em;

    // Save new project
    public Project save(Project p) {
        if (p.getId() == 0) { // new project
            em.persist(p);
            return p;
        } else { // existing project, use merge
            return em.merge(p);
        }
    }

    // Get all projects
    public List<Project> getAll() {
        return em.createQuery("from Project", Project.class).getResultList();
    }

    // Get project by ID
    public Project getById(int id) {
        return em.find(Project.class, id);
    }

    // Update project
    public Project update(Project p) {
        return em.merge(p);
    }

    // Delete project
    public String delete(int id) {
        Project p = em.find(Project.class, id);
        if (p != null) {
            em.remove(p);
            return "Project deleted";
        }
        return "Project not found";
    }
}
