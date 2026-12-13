package com.hirehub.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CompanyResponseDTO {

	private Long id;
    private String name;
    private String description;
    private String website;
    private String location;
    private String industry;
    private String companySize;
}
