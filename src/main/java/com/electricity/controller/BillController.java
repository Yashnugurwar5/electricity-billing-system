package com.electricity.controller;

import com.electricity.entity.Bill;
import com.electricity.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bill")
public class BillController {

    @Autowired
    private BillService service;

    @PostMapping("/generate")
    public Bill generate(@RequestParam String meterNumber, @RequestParam int units) {
        return service.generateBill(meterNumber, units);
    }

    @PutMapping("/pay/{id}")
    public Bill pay(@PathVariable Long id) {
        return service.payBill(id);
    }
}
