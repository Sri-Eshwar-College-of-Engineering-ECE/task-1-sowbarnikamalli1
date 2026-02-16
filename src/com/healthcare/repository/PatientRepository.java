package com.healthcare.repository;

import com.healthcare.model.Patient;

import java.util.ArrayList;
import java.util.List;

public class PatientRepository {

    private List<Patient> patients = new ArrayList<>();

    public void save(Patient patient) {
        patients.add(patient);
    }

    public List<Patient> findAll() {
        return patients;
    }

    public Patient findById(String patientId) {
        for (Patient patient : patients) {
            if (patient.getPatientId().equals(patientId)) {
                return patient;
            }
        }
        return null;
    }

    public void delete(String patientId) {
        patients.removeIf(patient -> patient.getPatientId().equals(patientId));
    }
}
