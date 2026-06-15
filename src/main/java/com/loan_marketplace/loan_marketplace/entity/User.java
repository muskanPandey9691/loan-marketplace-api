package com.loan_marketplace.loan_marketplace.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.loan_marketplace.loan_marketplace.enums.Role;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    private String email;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    private Integer creditScore;

    private BigDecimal income;

    @Enumerated(EnumType.STRING)
    private Role role;
}

