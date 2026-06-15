package com.loan_marketplace.loan_marketplace.controller;

import com.loan_marketplace.loan_marketplace.entity.Bank;
import com.loan_marketplace.loan_marketplace.service.BankService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/banks")
@RequiredArgsConstructor
public class BankController {

    private final BankService service;

    @PostMapping
    public Bank create(@RequestBody Bank bank) {
        return service.create(bank);
    }

    @GetMapping
    public List<Bank> getAll() {
        return service.getAll();
    }
}
