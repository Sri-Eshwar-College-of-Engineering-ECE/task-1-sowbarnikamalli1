package com.healthcare.service;

public class NotificationService {

    public void sendAppointmentConfirmation(String patientName,
                                            String doctorName) {

        System.out.println("Notification Sent:");
        System.out.println("Dear " + patientName +
                ", your appointment with Dr. " +
                doctorName + " is confirmed.");
    }

    public void sendPaymentConfirmation(String patientName,
                                        double amount) {

        System.out.println("Payment Notification:");
        System.out.println("Dear " + patientName +
                ", your payment of ₹" +
                amount + " was successful.");
    }
}
