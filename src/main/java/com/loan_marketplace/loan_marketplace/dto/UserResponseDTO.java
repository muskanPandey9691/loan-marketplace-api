package com.loan_marketplace.loan_marketplace.dto;

import com.loan_marketplace.loan_marketplace.enums.Role;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class UserResponseDTO {

    private Long id;

    private String name;

    private String email;

    private Integer creditScore;

    private BigDecimal income;

    private Role role;
}