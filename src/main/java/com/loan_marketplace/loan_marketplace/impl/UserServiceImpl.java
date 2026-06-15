package com.loan_marketplace.loan_marketplace.impl;

import com.loan_marketplace.loan_marketplace.dto.UserRequestDTO;
import com.loan_marketplace.loan_marketplace.dto.UserResponseDTO;
import com.loan_marketplace.loan_marketplace.entity.User;
import com.loan_marketplace.loan_marketplace.repository.UserRepository;
import com.loan_marketplace.loan_marketplace.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repo;

    private final PasswordEncoder passwordEncoder;


    @Override
    public UserResponseDTO register(UserRequestDTO dto) {

        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        user.setPassword(
                passwordEncoder.encode(
                        dto.getPassword()
                )
        );

        user.setCreditScore(dto.getCreditScore());
        user.setIncome(dto.getIncome());
        user.setRole(dto.getRole());

        User saved = repo.save(user);

        return UserResponseDTO.builder()
                .id(saved.getId())
                .name(saved.getName())
                .email(saved.getEmail())
                .creditScore(saved.getCreditScore())
                .income(saved.getIncome())
                .role(saved.getRole())
                .build();
    }
}
