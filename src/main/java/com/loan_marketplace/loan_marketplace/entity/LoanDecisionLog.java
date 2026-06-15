package com.loan_marketplace.loan_marketplace.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
public class LoanDecisionLog {

    @Id @GeneratedValue
    private Long id;

    private Long loanRequestId;
    private String decision;
}

