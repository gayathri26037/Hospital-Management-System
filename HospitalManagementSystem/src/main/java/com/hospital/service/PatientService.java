package com.hospital.service;

import com.hospital.model.Patient;
import java.util.List;

public interface PatientService {

    void savePatient(Patient patient);
    List<Patient> getAllPatients();
    Patient getPatientById(int id);
    void deletePatient(int id);
    List<Patient> searchByName(String name);
}