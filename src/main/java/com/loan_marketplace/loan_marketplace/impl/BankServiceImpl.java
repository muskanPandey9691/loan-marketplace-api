package com.loan_marketplace.loan_marketplace.impl;

import com.loan_marketplace.loan_marketplace.entity.Bank;
import com.loan_marketplace.loan_marketplace.repository.BankRepository;
import com.loan_marketplace.loan_marketplace.service.BankService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BankServiceImpl implements BankService {

    private final BankRepository repo;

    @Override
    public Bank create(Bank bank) {
        return repo.save(bank);
    }

    @Override
    public List<Bank> getAll() {
        return repo.findAll();
    }
}