package com.loan_marketplace.loan_marketplace.service.engine;

import com.loan_marketplace.loan_marketplace.entity.*;
import com.loan_marketplace.loan_marketplace.repository.LoanOfferRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OfferGenerationEngine {


    private final LoanOfferRepository loanOfferRepository;

    private final LoanMatchingService matchingService;


    public OfferGenerationEngine(
            LoanOfferRepository loanOfferRepository,
            LoanMatchingService matchingService
    ) {
        this.loanOfferRepository = loanOfferRepository;
        this.matchingService = matchingService;
    }


    public List<LoanOffer> generateOffers(
            LoanRequest loanRequest
    ) {


        List<Bank> eligibleBanks =
                matchingService.findEligibleBanks(loanRequest);


        List<LoanOffer> offers =
                eligibleBanks.stream()
                        .map(bank -> {

                            LoanOffer offer = new LoanOffer();

                            offer.setLoanRequest(loanRequest);

                            offer.setBank(bank);


                            offer.setApprovedAmount(
                                    loanRequest.getRequestedAmount()
                            );


                            offer.setInterestRate(
                                    bank.getBaseInterestRate()
                            );


                            offer.setApprovalProbability(
                                    BigDecimal.valueOf(80)
                            );


                            // initial ranking score calculation
                            BigDecimal score =
                                    BigDecimal.valueOf(80)
                                            .subtract(
                                                    bank.getBaseInterestRate()
                                            );


                            offer.setRankingScore(score);


                            return offer;

                        })
                        .toList();


        return loanOfferRepository.saveAll(offers);
    }
}
