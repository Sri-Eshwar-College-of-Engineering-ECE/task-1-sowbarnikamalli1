package com.healthcare.repository;

import com.healthcare.model.Bill;

import java.util.ArrayList;
import java.util.List;

public class BillingRepository {

    private List<Bill> bills = new ArrayList<>();

    public void save(Bill bill) {
        bills.add(bill);
    }

    public List<Bill> findAll() {
        return bills;
    }

    public Bill findById(String billId) {
        for (Bill bill : bills) {
            if (bill.getBillId().equals(billId)) {
                return bill;
            }
        }
        return null;
    }

    public List<Bill> findByPatientId(String patientId) {
        List<Bill> result = new ArrayList<>();

        for (Bill bill : bills) {
            if (bill.getPatientId().equals(patientId)) {
                result.add(bill);
            }
        }

        return result;
    }

    public void delete(String billId) {
        bills.removeIf(b -> b.getBillId().equals(billId));
    }
}
