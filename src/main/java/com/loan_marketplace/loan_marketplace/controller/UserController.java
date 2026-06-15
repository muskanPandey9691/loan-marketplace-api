package com.loan_marketplace.loan_marketplace.controller;

import com.loan_marketplace.loan_marketplace.dto.UserRequestDTO;
import com.loan_marketplace.loan_marketplace.dto.UserResponseDTO;
import com.loan_marketplace.loan_marketplace.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;


    @PostMapping
    public UserResponseDTO register(
            @RequestBody UserRequestDTO dto
    ) {
        return service.register(dto);
    }
}
