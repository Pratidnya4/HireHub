package com.hirehub.service;

import com.hirehub.dto.RecruiterRequestDTO;
import com.hirehub.dto.RecruiterResponseDTO;

public interface RecruiterService {

	RecruiterResponseDTO createRecruiter(Long userId,RecruiterRequestDTO dto);
	
	RecruiterResponseDTO getRecruiterById(Long recruiterId);
	
	RecruiterResponseDTO updateRecruiter(Long recruiterId, RecruiterRequestDTO dto);
}
