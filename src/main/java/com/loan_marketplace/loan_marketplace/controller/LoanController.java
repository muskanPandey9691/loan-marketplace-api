package com.loan_marketplace.loan_marketplace.controller;

import com.loan_marketplace.loan_marketplace.entity.Loan;
import com.loan_marketplace.loan_marketplace.service.engine.LoanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/loans")
public class LoanController {


    private final LoanService loanService;


    public LoanController(LoanService loanService){
        this.loanService = loanService;
    }


    @PostMapping
    public Loan createLoan(@RequestBody Loan loan){
        return loanService.createLoan(loan);
    }


    @GetMapping
    public List<Loan> getLoans(){
        return loanService.getAllLoans();
    }


    @GetMapping("/{id}")
    public Loan getLoan(@PathVariable Long id){
        return loanService.getLoanById(id);
    }
}
