package com.pvl.QualityDepartment.dao;

import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import com.pvl.QualityDepartment.entities.Department;
import java.util.List;

@Repository
@Transactional
public class DepartmentDao {

    @Autowired
    private EntityManager em;

    public Department save(Department dept) {
        em.persist(dept);
        return dept;
    }

    public List<Department> getAll() {
        return em.createQuery("from Department", Department.class).getResultList();
    }

    public Department getById(int id) {
        return em.find(Department.class, id);
    }

    public Department update(Department dept) {
        return em.merge(dept);
    }

    public String delete(int id) {
        Department d = em.find(Department.class, id);
        if (d != null) {
            em.remove(d);
            return "Department deleted";
        }
        return "Department not found";
    }
}
