package com.electricity.service;

import com.electricity.entity.Bill;
import com.electricity.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BillService {

    @Autowired
    private BillRepository repo;

    public double calculateBill(int units) {
        if (units <= 100) return units * 5;
        else if (units <= 300) return (100 * 5) + (units - 100) * 7;
        else return (100 * 5) + (200 * 7) + (units - 300) * 10;
    }

    public Bill generateBill(String meterNumber, int units) {
        Bill bill = new Bill();
        bill.setMeterNumber(meterNumber);
        bill.setUnitsConsumed(units);
        bill.setAmount(calculateBill(units));
        bill.setBillDate(LocalDate.now());
        bill.setDueDate(LocalDate.now().plusDays(15));
        bill.setPaid(false);
        return repo.save(bill);
    }

    public Bill payBill(Long id) {
        Bill bill = repo.findById(id).orElseThrow();
        bill.setPaid(true);
        return repo.save(bill);
    }
}
