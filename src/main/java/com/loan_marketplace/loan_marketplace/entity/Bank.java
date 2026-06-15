package com.loan_marketplace.loan_marketplace.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter @Setter
public class Bank {

    @Id @GeneratedValue
    private Long id;

    private String name;
    private Integer minCreditScore;
    private BigDecimal maxLoanAmount;
    private BigDecimal baseInterestRate;
}
