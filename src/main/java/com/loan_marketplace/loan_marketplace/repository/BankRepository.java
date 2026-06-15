package com.loan_marketplace.loan_marketplace.repository;

import com.loan_marketplace.loan_marketplace.entity.Bank;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankRepository
        extends JpaRepository<Bank,Long> {
}