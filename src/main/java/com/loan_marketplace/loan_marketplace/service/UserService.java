package com.loan_marketplace.loan_marketplace.service;

import com.loan_marketplace.loan_marketplace.dto.UserRequestDTO;
import com.loan_marketplace.loan_marketplace.dto.UserResponseDTO;

public interface UserService {

    UserResponseDTO register(UserRequestDTO request);

}
