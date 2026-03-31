package com.hospital.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hospital.model.Patient;
import com.hospital.repository.PatientRepository;
import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository repo;

    public void savePatient(Patient patient) {
        repo.save(patient);
    }

    public List<Patient> getAllPatients() {
        return repo.findAll();
    }

    public Patient getPatientById(int id) {
        return repo.findById(id).orElse(null);
    }

    public void deletePatient(int id) {
        repo.deleteById(id);
    }

    public List<Patient> searchByName(String name) {
        return repo.findByNameContaining(name);
    }
}