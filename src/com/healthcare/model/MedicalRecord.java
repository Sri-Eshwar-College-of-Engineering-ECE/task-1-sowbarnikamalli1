package com.healthcare.model;

import java.time.LocalDate;
import java.util.UUID;

public class MedicalRecord {

    private String recordId;
    private String patientId;
    private String diagnosis;
    private String prescription;
    private LocalDate visitDate;

    public MedicalRecord(String patientId, String diagnosis, String prescription, LocalDate visitDate) {
        this.recordId = UUID.randomUUID().toString();
        this.patientId = patientId;
        this.diagnosis = diagnosis;
        this.prescription = prescription;
        this.visitDate = visitDate;
    }

    public String getRecordId() {
        return recordId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getPrescription() {
        return prescription;
    }

    public LocalDate getVisitDate() {
        return visitDate;
    }

    @Override
    public String toString() {
        return "MedicalRecord{" +
                "recordId='" + recordId + '\'' +
                ", diagnosis='" + diagnosis + '\'' +
                ", visitDate=" + visitDate +
                '}';
    }
}
