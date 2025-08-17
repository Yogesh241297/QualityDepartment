package com.pvl.QualityDepartment.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pvl.QualityDepartment.dao.DepartmentDao;
import com.pvl.QualityDepartment.entities.Department;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class DepartmentService {

    @Autowired
    private DepartmentDao dao;

    // ✅ inject EntityManager
    @PersistenceContext
    private EntityManager entityManager;

    public Department addDepartment(Department d) {
        return dao.save(d);
    }

    public List<Department> getDepartments() {
        return dao.getAll();
    }

    public Department getDepartmentById(int id) {
        return dao.getById(id);
    }

    public Department updateDepartment(int id, Department dept) {
        Department existing = entityManager.find(Department.class, id);
        if (existing == null) {
            throw new RuntimeException("Department not found with id " + id);
        }

        existing.setDepartmentName(dept.getDepartmentName());
        existing.setName(dept.getName());

        return entityManager.merge(existing); // ✅ update
    }

    public String deleteDepartment(int id) {
        return dao.delete(id);
    }

    public List<Department> getAllDepartments() {
        return dao.getAll();
    }
}
