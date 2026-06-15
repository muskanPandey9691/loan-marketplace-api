package com.loan_marketplace.loan_marketplace.service.engine;

import com.loan_marketplace.loan_marketplace.entity.Loan;
import com.loan_marketplace.loan_marketplace.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanService {

    private final LoanRepository loanRepository;


    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }


    public Loan createLoan(Loan loan){
        return loanRepository.save(loan);
    }


    public List<Loan> getAllLoans(){
        return loanRepository.findAll();
    }


    public Loan getLoanById(Long id){
        return loanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
    }
}

