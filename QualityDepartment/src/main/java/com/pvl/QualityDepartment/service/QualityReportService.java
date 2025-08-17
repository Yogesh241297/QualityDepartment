package com.pvl.QualityDepartment.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pvl.QualityDepartment.dao.QualityReportDao;
import com.pvl.QualityDepartment.entities.QualityReport;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class QualityReportService {

    @Autowired
    private QualityReportDao dao;

    public QualityReport addQualityReport(QualityReport qr) {
        return dao.save(qr);
    }

    public List<QualityReport> getAllQualityReports() {
        return dao.getAll();
    }

    public QualityReport getQualityReportById(int id) {
        return dao.getById(id);
    }

    public QualityReport updateQualityReport(QualityReport qr) {
        return dao.update(qr);
    }

    public String deleteQualityReport(int id) {
        return dao.delete(id);
    }
}
