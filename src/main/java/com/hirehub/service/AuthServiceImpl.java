package com.hirehub.service;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hirehub.dto.LoginRequestDTO;
import com.hirehub.dto.LoginResponseDTO;
import com.hirehub.entity.User;
import com.hirehub.repository.UserRepository;
import com.hirehub.security.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{
	
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;

	@Override
	public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
		
		User user = userRepository.findByEmail(loginRequestDTO.getEmail())
				.orElseThrow(() -> new BadCredentialsException("Invalid email or password"));
		
		if(!passwordEncoder.matches(loginRequestDTO.getPassword(), user.getPassword())) {
			throw new BadCredentialsException("Invalid email or password");
		}
		
		String token = jwtService.generateToken(user);
	
		return new LoginResponseDTO(token, "Bearer", user.getId(), user.getName(), user.getEmail(), user.getRole());
	}

}
