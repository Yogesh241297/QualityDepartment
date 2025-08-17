package com.pvl.QualityDepartment.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "department")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // ✅ First column
    @Column(name = "department_name", nullable = false)
    private String departmentName;

    // ✅ Second column
    @Column(name = "name", nullable = false)
    private String name;

    // --- Constructors ---
    public Department() {}

    public Department(int id, String departmentName, String name) {
        this.id = id;
        this.departmentName = departmentName;
        this.name = name;
    }

    // --- Getters & Setters ---
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // --- toString() ---
    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", departmentName='" + departmentName + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
