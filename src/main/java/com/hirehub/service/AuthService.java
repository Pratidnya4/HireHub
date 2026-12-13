package com.hirehub.service;

import com.hirehub.dto.LoginRequestDTO;
import com.hirehub.dto.LoginResponseDTO;

public interface AuthService {

	LoginResponseDTO login(LoginRequestDTO loginRequestDTO);
}
