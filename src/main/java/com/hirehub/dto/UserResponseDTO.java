package com.hirehub.dto;

import com.hirehub.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UserResponseDTO {

	private Long id;
	
	private String name;
	
	private String email;
	
	private Role role;
}
