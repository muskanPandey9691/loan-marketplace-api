package com.loan_marketplace.loan_marketplace.entity;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter @Setter
public class LoanOffer {

    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    private LoanRequest loanRequest;

    @ManyToOne
    private Bank bank;

    private BigDecimal interestRate;
    private BigDecimal approvedAmount;
    private BigDecimal approvalProbability;
    private BigDecimal rankingScore;
}