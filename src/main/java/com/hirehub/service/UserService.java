package com.hirehub.service;

import java.util.List;

import com.hirehub.dto.UserRequestDTO;
import com.hirehub.dto.UserResponseDTO;


public interface UserService {

	UserResponseDTO registerUser(UserRequestDTO userRequestDTO);
	
	UserResponseDTO registerUserByAdmin(UserRequestDTO userRequestDTO);
	
	UserResponseDTO getUserById(Long id);
	
	List<UserResponseDTO> getAllUsers();
}
