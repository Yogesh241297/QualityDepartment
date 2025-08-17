package com.pvl.QualityDepartment.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.pvl.QualityDepartment.service.QualityReportService;
import com.pvl.QualityDepartment.entities.QualityReport;
import java.util.List;

@RestController
@RequestMapping("/PranavVikas")
public class QualityReportController {

    @Autowired
    private QualityReportService service;

    // Add new report
    @PostMapping("/addallqualityreports")
    public QualityReport addReport(@RequestBody QualityReport qr) {
        return service.addQualityReport(qr);
    }

    // Get all reports
    @GetMapping("/getallqualityreports")
    public List<QualityReport> getReports() {
        return service.getAllQualityReports();
    }

    // Get report by ID
    @GetMapping("/getqualityreport/{id}")
    public QualityReport getReportById(@PathVariable int id) {
        return service.getQualityReportById(id);
    }

    // Update report
    @PutMapping("/updatequalityreport")
    public QualityReport updateReport(@RequestBody QualityReport qr) {
        return service.updateQualityReport(qr);
    }

    // Delete report
    @DeleteMapping("/deletequalityreport/{id}")
    public String deleteReport(@PathVariable int id) {
        return service.deleteQualityReport(id);
    }
}
