package com.pvl.QualityDepartment.dao;

import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import com.pvl.QualityDepartment.entities.Employee;
import java.util.List;

@Repository
@Transactional
public class EmployeeDao {

    @Autowired
    private EntityManager em;

    public Employee save(Employee emp) {
        em.persist(emp);
        return emp;
    }

    public List<Employee> getAll() {
        return em.createQuery("from Employee", Employee.class).getResultList();
    }

    public Employee getById(int id) {
        return em.find(Employee.class, id);
    }

    public Employee update(Employee emp) {
        return em.merge(emp);
    }

    public String delete(int id) {
        Employee e = em.find(Employee.class, id);
        if (e != null) {
            em.remove(e);
            return "Employee deleted";
        }
        return "Employee not found";
    }
}
