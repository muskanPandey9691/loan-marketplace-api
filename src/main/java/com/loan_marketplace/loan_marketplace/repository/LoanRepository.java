package com.loan_marketplace.loan_marketplace.repository;

import com.loan_marketplace.loan_marketplace.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Long> {

}
