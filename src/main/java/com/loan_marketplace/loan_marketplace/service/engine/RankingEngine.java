package com.loan_marketplace.loan_marketplace.service.engine;


import com.loan_marketplace.loan_marketplace.entity.LoanOffer;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class RankingEngine {

    public List<LoanOffer> rank(List<LoanOffer> offers){

        for(LoanOffer offer : offers){

            double score =
                    offer.getApprovalProbability().doubleValue()
                            -
                            offer.getInterestRate().doubleValue();

            offer.setRankingScore(
                    BigDecimal.valueOf(score)
            );
        }

        return offers.stream()
                .sorted(
                        (a,b)-> b.getRankingScore()
                                .compareTo(a.getRankingScore())
                )
                .toList();
    }
}
