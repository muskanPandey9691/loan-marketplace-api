package com.loan_marketplace.loan_marketplace.dto;

import com.loan_marketplace.loan_marketplace.enums.Role;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class UserRequestDTO {

    private String name;

    private String email;

    private String password;

    private Integer creditScore;

    private BigDecimal income;

    private Role role;
}