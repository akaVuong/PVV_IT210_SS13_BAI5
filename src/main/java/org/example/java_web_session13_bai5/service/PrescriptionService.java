package org.example.java_web_session13_bai5.service;

import lombok.RequiredArgsConstructor;
import org.example.java_web_session13_bai5.model.Prescription;
import org.example.java_web_session13_bai5.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PrescriptionService {

    private final PrescriptionRepository repo;

    public List<Prescription> getAll() {
        return repo.findAll();
    }

    public void save(Prescription p) {
        repo.save(p);
    }

    public List<Prescription> search(String patientId) {
        return repo.findByPatientId(patientId);
    }
}
