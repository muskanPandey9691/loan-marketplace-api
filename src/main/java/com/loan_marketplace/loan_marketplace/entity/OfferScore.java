package com.loan_marketplace.loan_marketplace.entity;



import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter @Setter
public class OfferScore {

    @Id @GeneratedValue
    private Long id;

    @OneToOne
    private LoanOffer loanOffer;

    private BigDecimal finalScore;
}
