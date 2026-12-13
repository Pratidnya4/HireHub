package com.hirehub.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CandidateResponseDTO {

	 	private Long id;
	    private Long userId;
	    private String name;
	    private String email;
	    private String phone;
	    private String location;
	    private String skills;
	    private Integer experience;
	    private String education;
	    private String bio;
}
