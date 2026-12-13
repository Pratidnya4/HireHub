package com.hirehub.dto;

import java.time.LocalDateTime;

import com.hirehub.enums.ApplicationStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ApplicationResponseDTO {

	private Long id;
	
	private Long candidateId;
	private String candidateName;
	
	private Long jobId;
	private String jobTitle;
	
	private String coverLetter;
	private String resumeUrl;
	
	private ApplicationStatus status;
	
	private LocalDateTime appliedAt;
	private LocalDateTime updatedAT;
}
