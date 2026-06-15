package com.loan_marketplace.loan_marketplace.repository;

import com.loan_marketplace.loan_marketplace.entity.LoanRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRequestRepository
        extends JpaRepository<LoanRequest,Long> {
}