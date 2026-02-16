package com.healthcare.model;

import java.time.LocalDate;
import java.util.UUID;

public class Bill {

    private String billId;
    private String patientId;
    private double amount;
    private String status; // Paid / Unpaid
    private LocalDate billDate;

    public Bill(String patientId, double amount, LocalDate billDate) {
        this.billId = UUID.randomUUID().toString();
        this.patientId = patientId;
        this.amount = amount;
        this.status = "Unpaid";
        this.billDate = billDate;
    }

    public String getBillId() {
        return billId;
    }

    public String getPatientId() {
        return patientId;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getBillDate() {
        return billDate;
    }

    public void markAsPaid() {
        this.status = "Paid";
    }

    @Override
    public String toString() {
        return "Bill{" +
                "billId='" + billId + '\'' +
                ", amount=" + amount +
                ", status='" + status + '\'' +
                '}';
    }
}
