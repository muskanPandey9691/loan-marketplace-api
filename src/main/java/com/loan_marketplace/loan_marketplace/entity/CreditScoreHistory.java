package com.loan_marketplace.loan_marketplace.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
public class CreditScoreHistory {

    @Id @GeneratedValue
    private Long id;

    private Long userId;
    private Integer oldScore;
    private Integer newScore;
}
