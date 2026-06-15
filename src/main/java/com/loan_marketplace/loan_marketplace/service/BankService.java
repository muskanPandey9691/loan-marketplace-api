package com.loan_marketplace.loan_marketplace.service;

import com.loan_marketplace.loan_marketplace.entity.Bank;
import java.util.List;

public interface BankService {

    Bank create(Bank bank);

    List<Bank> getAll();
}