package com.healthcare.service;

import com.healthcare.model.Patient;
import com.healthcare.repository.PatientRepository;

import java.util.List;

public class PatientService {

    private PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient registerPatient(String name, int age, String gender,
                                    String phone, String email) {

        if (age <= 0) {
            throw new IllegalArgumentException("Invalid age");
        }

        Patient patient = new Patient(name, age, gender, phone, email);
        patientRepository.save(patient);

        return patient;
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient findPatientById(String id) {
        return patientRepository.findById(id);
    }
}
