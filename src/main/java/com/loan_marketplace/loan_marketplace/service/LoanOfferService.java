package com.loan_marketplace.loan_marketplace.service;

import com.loan_marketplace.loan_marketplace.dto.OfferResponseDTO;

import java.util.List;

public interface LoanOfferService {

    List<OfferResponseDTO> getOffers(Long requestId);
}