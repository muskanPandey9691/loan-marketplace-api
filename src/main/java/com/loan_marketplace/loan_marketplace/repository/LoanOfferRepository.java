package com.loan_marketplace.loan_marketplace.repository;

import com.loan_marketplace.loan_marketplace.entity.LoanOffer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanOfferRepository
        extends JpaRepository<LoanOffer,Long> {

    List<LoanOffer> findByLoanRequestId(Long id);
}