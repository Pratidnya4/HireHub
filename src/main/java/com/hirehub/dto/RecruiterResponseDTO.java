package com.hirehub.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RecruiterResponseDTO {

	private Long id;
	private Long userId;
	private String name;
	private String email;
	private String phone;
	private String designation;
	private Long companyId;
	private String companyName;
}
