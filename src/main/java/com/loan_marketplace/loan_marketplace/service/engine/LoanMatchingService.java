package com.loan_marketplace.loan_marketplace.service.engine;

import com.loan_marketplace.loan_marketplace.entity.Bank;
import com.loan_marketplace.loan_marketplace.entity.LoanRequest;
import com.loan_marketplace.loan_marketplace.repository.BankRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanMatchingService {


    private final BankRepository bankRepository;
    private final EligibilityEngine eligibilityEngine;


    public LoanMatchingService(
            BankRepository bankRepository,
            EligibilityEngine eligibilityEngine
    ) {
        this.bankRepository = bankRepository;
        this.eligibilityEngine = eligibilityEngine;
    }


    public List<Bank> findEligibleBanks(LoanRequest loanRequest){

        return bankRepository.findAll()
                .stream()
                .filter(bank ->
                        eligibilityEngine.isEligible(
                                loanRequest,
                                bank
                        )
                )
                .toList();
    }
}
