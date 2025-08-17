package com.pvl.QualityDepartment.dao;

import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import com.pvl.QualityDepartment.entities.QualityReport;
import java.util.List;

@Repository
@Transactional
public class QualityReportDao {

    @Autowired
    private EntityManager em;

    public QualityReport save(QualityReport qr) {
        em.persist(qr);
        return qr;
    }

    public List<QualityReport> getAll() {
        return em.createQuery("from QualityReport", QualityReport.class).getResultList();
    }

    public QualityReport getById(int id) {
        return em.find(QualityReport.class, id);
    }

    public QualityReport update(QualityReport qr) {
        return em.merge(qr);
    }

    public String delete(int id) {
        QualityReport qr = em.find(QualityReport.class, id);
        if (qr != null) {
            em.remove(qr);
            return "QualityReport deleted";
        }
        return "QualityReport not found";
    }
}
