package com.loan_marketplace.loan_marketplace.impl;

import com.loan_marketplace.loan_marketplace.dto.OfferResponseDTO;
import com.loan_marketplace.loan_marketplace.entity.LoanOffer;
import com.loan_marketplace.loan_marketplace.repository.LoanOfferRepository;
import com.loan_marketplace.loan_marketplace.service.LoanOfferService;
import com.loan_marketplace.loan_marketplace.service.engine.RankingEngine;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanOfferServiceImpl implements LoanOfferService {

    private final LoanOfferRepository repo;

    private final RankingEngine ranking;

    @Override
    public List<OfferResponseDTO> getOffers(Long id) {

        List<LoanOffer> offers =
                repo.findByLoanRequestId(id);

        List<LoanOffer> rankedOffers =
                ranking.rank(offers);

        repo.saveAll(rankedOffers);

        return rankedOffers.stream()
                .map(offer ->
                        OfferResponseDTO.builder()
                                .offerId(offer.getId())
                                .bankName(offer.getBank().getName())
                                .interestRate(offer.getInterestRate())
                                .approvedAmount(offer.getApprovedAmount())
                                .approvalProbability(offer.getApprovalProbability())
                                .rankingScore(offer.getRankingScore())
                                .build()
                )
                .toList();
    }
}