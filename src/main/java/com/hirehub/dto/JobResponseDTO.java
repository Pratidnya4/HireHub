package com.hirehub.dto;

import java.time.LocalDate;

import com.hirehub.enums.EmploymentType;
import com.hirehub.enums.JobStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class JobResponseDTO {

		private Long id;
		private String title;
	    private String description;
	    private String requirements;
	    private String location;
	    private Double salaryMin;
	    private Double salaryMax;
	    private Integer experienceRequired;
	    private EmploymentType employmentType;
	    private JobStatus status;
	    private String skills;
	    private LocalDate postedDate;
	    private LocalDate deadline;
	    private Long companyId;
	    private String companyName;
}
