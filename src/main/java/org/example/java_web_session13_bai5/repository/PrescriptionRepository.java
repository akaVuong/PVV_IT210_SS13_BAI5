package org.example.java_web_session13_bai5.repository;

import lombok.RequiredArgsConstructor;
import org.example.java_web_session13_bai5.model.Prescription;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@RequiredArgsConstructor
@Transactional
public class PrescriptionRepository {

    private final SessionFactory sessionFactory;

    public List<Prescription> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Prescription", Prescription.class)
                .list();
    }

    public void save(Prescription p) {
        sessionFactory.getCurrentSession().persist(p);
    }

    public List<Prescription> findByPatientId(String patientId) {
        String hql = "FROM Prescription p WHERE p.patientId = :pid";

        return sessionFactory.getCurrentSession()
                .createQuery(hql, Prescription.class)
                .setParameter("pid", patientId)
                .list();
    }
}
