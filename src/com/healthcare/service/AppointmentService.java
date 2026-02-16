package com.healthcare.service;

import com.healthcare.model.Appointment;
import com.healthcare.repository.AppointmentRepository;

import java.time.LocalDateTime;
import java.util.List;

public class AppointmentService {

    private AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public Appointment bookAppointment(String patientId,
                                       String doctorName,
                                       LocalDateTime dateTime) {

        if (dateTime.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Appointment date cannot be in the past");
        }

        Appointment appointment =
                new Appointment(patientId, doctorName, dateTime);

        appointmentRepository.save(appointment);

        return appointment;
    }

    public void cancelAppointment(String appointmentId) {
        Appointment appointment =
                appointmentRepository.findById(appointmentId);

        if (appointment != null) {
            appointment.cancelAppointment();
        }
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }
}
