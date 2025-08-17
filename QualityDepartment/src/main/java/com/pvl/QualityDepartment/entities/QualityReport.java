package com.pvl.QualityDepartment.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "quality_report")
public class QualityReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String reportName;
    private String description;
    private int employeeId;
    private int projectId;

    public QualityReport() {}

    public QualityReport(String reportName, String description, int employeeId, int projectId) {
        this.reportName = reportName;
        this.description = description;
        this.employeeId = employeeId;
        this.projectId = projectId;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getReportName() { return reportName; }
    public void setReportName(String reportName) { this.reportName = reportName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }

    public int getProjectId() { return projectId; }
    public void setProjectId(int projectId) { this.projectId = projectId; }

    @Override
    public String toString() {
        return "QualityReport{" +
                "id=" + id +
                ", reportName='" + reportName + '\'' +
                ", description='" + description + '\'' +
                ", employeeId=" + employeeId +
                ", projectId=" + projectId +
                '}';
    }
}
