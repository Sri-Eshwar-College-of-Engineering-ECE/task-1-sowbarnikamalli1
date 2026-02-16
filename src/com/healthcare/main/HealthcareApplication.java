package com.healthcare.main;

import com.healthcare.model.Patient;
import com.healthcare.model.Appointment;
import com.healthcare.model.Bill;

import com.healthcare.repository.PatientRepository;
import com.healthcare.repository.AppointmentRepository;
import com.healthcare.repository.BillingRepository;

import com.healthcare.service.PatientService;
import com.healthcare.service.AppointmentService;
import com.healthcare.service.BillingService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class HealthcareApplication {

    public static void main(String[] args) {

        // Initialize repositories
        PatientRepository patientRepository = new PatientRepository();
        AppointmentRepository appointmentRepository = new AppointmentRepository();
        BillingRepository billingRepository = new BillingRepository();

        // Initialize services
        PatientService patientService = new PatientService(patientRepository);
        AppointmentService appointmentService = new AppointmentService(appointmentRepository);
        BillingService billingService = new BillingService(billingRepository);

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Healthcare Patient Portal =====");
            System.out.println("1. Register Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Book Appointment");
            System.out.println("4. View Appointments");
            System.out.println("5. Generate Bill");
            System.out.println("6. View Bills");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Age: ");
                        int age = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Enter Gender: ");
                        String gender = scanner.nextLine();

                        System.out.print("Enter Phone: ");
                        String phone = scanner.nextLine();

                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();

                        Patient patient = patientService
                                .registerPatient(name, age, gender, phone, email);

                        System.out.println("Patient Registered Successfully!");
                        System.out.println("Patient ID: " + patient.getPatientId());
                        break;

                    case 2:
                        List<Patient> patients = patientService.getAllPatients();
                        patients.forEach(System.out::println);
                        break;

                    case 3:
                        System.out.print("Enter Patient ID: ");
                        String patientId = scanner.nextLine();

                        System.out.print("Enter Doctor Name: ");
                        String doctor = scanner.nextLine();

                        System.out.print("Enter Appointment DateTime (yyyy-MM-ddTHH:mm): ");
                        String dateInput = scanner.nextLine();

                        LocalDateTime dateTime = LocalDateTime.parse(dateInput);

                        Appointment appointment =
                                appointmentService.bookAppointment(patientId, doctor, dateTime);

                        System.out.println("Appointment Booked!");
                        System.out.println("Appointment ID: " + appointment.getAppointmentId());
                        break;

                    case 4:
                        List<Appointment> appointments =
                                appointmentService.getAllAppointments();
                        appointments.forEach(System.out::println);
                        break;

                    case 5:
                        System.out.print("Enter Patient ID: ");
                        String billPatientId = scanner.nextLine();

                        System.out.print("Enter Amount: ");
                        double amount = scanner.nextDouble();
                        scanner.nextLine();

                        Bill bill = billingService.generateBill(billPatientId, amount);

                        System.out.println("Bill Generated!");
                        System.out.println("Bill ID: " + bill.getBillId());
                        break;

                    case 6:
                        List<Bill> bills = billingService.getAllBills();
                        bills.forEach(System.out::println);
                        break;

                    case 0:
                        System.out.println("Exiting application...");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 0);

        scanner.close();
    }
}
