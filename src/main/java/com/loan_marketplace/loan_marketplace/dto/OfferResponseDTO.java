package com.loan_marketplace.loan_marketplace.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class OfferResponseDTO {

    private Long offerId;

    private String bankName;

    private BigDecimal interestRate;

    private BigDecimal approvedAmount;

    private BigDecimal approvalProbability;

    private BigDecimal rankingScore;
}
