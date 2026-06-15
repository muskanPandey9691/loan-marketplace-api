package com.loan_marketplace.loan_marketplace.impl;

import com.loan_marketplace.loan_marketplace.entity.LoanRequest;
import com.loan_marketplace.loan_marketplace.entity.User;
import com.loan_marketplace.loan_marketplace.exception.ResourceNotFoundException;
import com.loan_marketplace.loan_marketplace.repository.LoanRequestRepository;
import com.loan_marketplace.loan_marketplace.repository.UserRepository;
import com.loan_marketplace.loan_marketplace.service.LoanRequestService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class LoanRequestServiceImpl implements LoanRequestService {


    private final LoanRequestRepository loanRequestRepository;

    private final UserRepository userRepository;


    @Override
    public LoanRequest create(
            Long userId,
            LoanRequest loanRequest
    ) {

        User user =
                userRepository.findById(userId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException("User not found")
                        );


        loanRequest.setUser(user);


        return loanRequestRepository.save(loanRequest);
    }
}
