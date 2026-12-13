package com.hirehub.service;

import org.springframework.stereotype.Service;

import com.hirehub.dto.RecruiterRequestDTO;
import com.hirehub.dto.RecruiterResponseDTO;
import com.hirehub.entity.Company;
import com.hirehub.entity.Recruiter;
import com.hirehub.entity.User;
import com.hirehub.exception.DuplicateResourceException;
import com.hirehub.exception.ResourceNotFoundException;
import com.hirehub.repository.CompanyRepository;
import com.hirehub.repository.RecruiterRepository;
import com.hirehub.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RecruiterServiceImpl implements RecruiterService{
	
	private final RecruiterRepository recruiterRepository;
	private final UserRepository userRepository;
	private final CompanyRepository companyRepository;
	

	@Override
	public RecruiterResponseDTO createRecruiter(Long userId, RecruiterRequestDTO dto) {
		User user = userRepository.findById(userId)
				.orElseThrow(()-> new ResourceNotFoundException(
						"User not found with ID: "+userId));
		
		if(recruiterRepository.existsByUserId(userId)) {
			throw new DuplicateResourceException(
					"Recruiter profile already exists for this user");
		}
		
		Company company = companyRepository.findById(dto.getCompanyId())
	            .orElseThrow(() ->
	                    new ResourceNotFoundException(
	                            "Company not found with id: " + dto.getCompanyId()));
		
		Recruiter recruiter = new Recruiter();
		
		recruiter.setUser(user);
		recruiter.setCompany(company);
		recruiter.setPhone(dto.getPhone());
		recruiter.setDestination(dto.getDesignation());
		
		Recruiter savedRecruiter = recruiterRepository.save(recruiter);
		
		return convertToResponseDTO(savedRecruiter);
	}


	@Override
	public RecruiterResponseDTO getRecruiterById(Long recruiterId) {
		
		Recruiter recruiter = recruiterRepository.findById(recruiterId)
				.orElseThrow(()-> new ResourceNotFoundException(
						"Recruiter not found with Id: "+recruiterId));
		
		return convertToResponseDTO(recruiter);
	}

	@Override
	public RecruiterResponseDTO updateRecruiter(Long recruiterId, RecruiterRequestDTO dto) {
		
		Recruiter recruiter = recruiterRepository.findById(recruiterId)
				.orElseThrow(()-> new ResourceNotFoundException(
						"Recruiter not found with Id: "+recruiterId));
		
		Company company = companyRepository.findById(dto.getCompanyId())
				.orElseThrow(()-> new ResourceNotFoundException(
						"Company not found with ID:" +dto.getCompanyId()));
				
		recruiter.setPhone(dto.getPhone());
		recruiter.setDestination(dto.getDesignation());
		recruiter.setCompany(company);
		
		Recruiter updateRecruiter = recruiterRepository.save(recruiter);
		
		return convertToResponseDTO(updateRecruiter);
	}
	
	private RecruiterResponseDTO convertToResponseDTO(Recruiter recruiter) {
		
		return new RecruiterResponseDTO(
				recruiter.getId(),
				recruiter.getUser().getId(),
				recruiter.getUser().getName(),
				recruiter.getUser().getEmail(),
				recruiter.getPhone(),
				recruiter.getDestination(),
				recruiter.getCompany().getId(),
				recruiter.getCompany().getName()
		);
	}

}
