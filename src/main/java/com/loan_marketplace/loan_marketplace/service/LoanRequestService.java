package com.loan_marketplace.loan_marketplace.service;

import com.loan_marketplace.loan_marketplace.entity.LoanRequest;

public interface LoanRequestService {

    LoanRequest create(Long userId, LoanRequest loanRequest);

}
