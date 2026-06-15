package com.loan_marketplace.loan_marketplace.controller;

import com.loan_marketplace.loan_marketplace.dto.OfferResponseDTO;
import com.loan_marketplace.loan_marketplace.service.LoanOfferService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/offers")
@RequiredArgsConstructor
public class LoanOfferController {

    private final LoanOfferService service;

    @GetMapping("/{requestId}")
    public List<OfferResponseDTO> get(
            @PathVariable Long requestId
    ) {
        return service.getOffers(requestId);
    }
}
