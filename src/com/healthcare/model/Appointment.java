package com.healthcare.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Appointment {

    private String appointmentId;
    private String patientId;
    private String doctorName;
    private LocalDateTime appointmentDate;
    private String status; // Scheduled, Completed, Cancelled

    public Appointment(String patientId, String doctorName, LocalDateTime appointmentDate) {
        this.appointmentId = UUID.randomUUID().toString();
        this.patientId = patientId;
        this.doctorName = doctorName;
        this.appointmentDate = appointmentDate;
        this.status = "Scheduled";
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public LocalDateTime getAppointmentDate() {
        return appointmentDate;
    }

    public String getStatus() {
        return status;
    }

    public void cancelAppointment() {
        this.status = "Cancelled";
    }

    public void completeAppointment() {
        this.status = "Completed";
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "appointmentId='" + appointmentId + '\'' +
                ", doctorName='" + doctorName + '\'' +
                ", date=" + appointmentDate +
                ", status='" + status + '\'' +
                '}';
    }
}
