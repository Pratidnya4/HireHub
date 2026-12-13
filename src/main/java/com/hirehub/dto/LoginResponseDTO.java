package com.hirehub.dto;

import com.hirehub.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoginResponseDTO {

	private String token;
	private String tokeType;
	private Long userId;
	private String name;
	private String email;
	private Role role;
}
