package com.loan_marketplace.loan_marketplace.controller;
import com.loan_marketplace.loan_marketplace.exception.BadRequestException;
import com.loan_marketplace.loan_marketplace.dto.LoginRequestDTO;
import com.loan_marketplace.loan_marketplace.dto.LoginResponseDTO;
import com.loan_marketplace.loan_marketplace.security.JwtUtil;
import com.loan_marketplace.loan_marketplace.entity.User;
import com.loan_marketplace.loan_marketplace.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public LoginResponseDTO login(
            @RequestBody LoginRequestDTO request
    ) {

        User user = userRepository.findByEmail(
                        request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Invalid email or password"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new BadRequestException(
                    "Invalid email or password");
        }

        String token =
                jwtUtil.generateToken(
                        user.getEmail());

        return new LoginResponseDTO(token);
    }
}
