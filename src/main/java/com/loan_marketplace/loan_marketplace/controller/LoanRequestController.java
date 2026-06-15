package com.loan_marketplace.loan_marketplace.controller;

import com.loan_marketplace.loan_marketplace.entity.LoanRequest;
import com.loan_marketplace.loan_marketplace.service.LoanRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loan")
@RequiredArgsConstructor
public class LoanRequestController {

    private final LoanRequestService service;

    @PostMapping("/{userId}")
    public LoanRequest create(@PathVariable Long userId,
                              @RequestBody LoanRequest req) {
        return service.create(userId, req);
    }
}
