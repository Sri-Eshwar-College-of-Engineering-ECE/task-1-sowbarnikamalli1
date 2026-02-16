package com.healthcare.service;

import com.healthcare.model.Bill;
import com.healthcare.repository.BillingRepository;

import java.time.LocalDate;
import java.util.List;

public class BillingService {

    private BillingRepository billingRepository;

    public BillingService(BillingRepository billingRepository) {
        this.billingRepository = billingRepository;
    }

    public Bill generateBill(String patientId, double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        Bill bill = new Bill(patientId, amount, LocalDate.now());
        billingRepository.save(bill);

        return bill;
    }

    public void payBill(String billId) {
        Bill bill = billingRepository.findById(billId);

        if (bill != null) {
            bill.markAsPaid();
        }
    }

    public List<Bill> getAllBills() {
        return billingRepository.findAll();
    }
}
