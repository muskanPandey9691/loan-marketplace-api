package com.loan_marketplace.loan_marketplace.service.engine;

import com.loan_marketplace.loan_marketplace.entity.Bank;
import com.loan_marketplace.loan_marketplace.entity.LoanRequest;
import org.springframework.stereotype.Service;

@Service
public class EligibilityEngine {


    public boolean isEligible(
            LoanRequest loanRequest,
            Bank bank
    ) {

        boolean amountCheck =
                loanRequest.getRequestedAmount()
                        .compareTo(bank.getMaxLoanAmount()) <= 0;


        boolean creditScoreCheck =
                loanRequest.getUser()
                        .getCreditScore()
                        >= bank.getMinCreditScore();


        return amountCheck && creditScoreCheck;
    }
}
