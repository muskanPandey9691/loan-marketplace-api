package com.loan_marketplace.loan_marketplace.entity;

import com.loan_marketplace.loan_marketplace.enums.LoanStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class LoanRequest {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private User user;

    private BigDecimal requestedAmount;

    private Integer tenureMonths;

    @Enumerated(EnumType.STRING)
    private LoanStatus status;
}
