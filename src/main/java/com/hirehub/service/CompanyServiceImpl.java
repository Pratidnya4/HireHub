package com.hirehub.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hirehub.dto.CompanyRequestDTO;
import com.hirehub.dto.CompanyResponseDTO;
import com.hirehub.entity.Company;
import com.hirehub.exception.ResourceNotFoundException;
import com.hirehub.repository.CompanyRepository;

@Service
public class CompanyServiceImpl implements CompanyService {
	
	private final CompanyRepository companyRepository;
	
	public CompanyServiceImpl(CompanyRepository companyRepository) {
		this.companyRepository = companyRepository;
	}

	@Override
	public CompanyResponseDTO createCompany(CompanyRequestDTO dto) {
		Company company = new Company();
		
		company.setName(dto.getName());
		company.setDescription(dto.getDescription());
		company.setWebsite(dto.getWebsite());
		company.setLocation(dto.getLocation());
		company.setIndustry(dto.getIndustry());
		company.setCompanySize(dto.getCompanySize());
		
		Company savedCompany = companyRepository.save(company);
		
		return convertToResponseDTO(savedCompany);
	}


	@Override
	public CompanyResponseDTO getCompanyById(Long companyId) {
		Company company = companyRepository.findById(companyId)
		.orElseThrow(()-> new ResourceNotFoundException(
				"Company not found with id: "+ companyId));
		
		return convertToResponseDTO(company);
	}

	@Override
	public List<CompanyResponseDTO> getAllCompanies() {
		return companyRepository.findAll()
				.stream()
				.map(this :: convertToResponseDTO)
				.toList();
	}

	@Override
	public CompanyResponseDTO updateCompany(Long companyId, CompanyRequestDTO dto) {
		Company company = companyRepository.findById(companyId)
				.orElseThrow(()-> new ResourceNotFoundException(
						"Company not found with id: "+ companyId));
		
		company.setName(dto.getName());
		company.setDescription(dto.getDescription());
		company.setWebsite(dto.getWebsite());
		company.setLocation(dto.getLocation());
		company.setIndustry(dto.getIndustry());
		company.setCompanySize(dto.getCompanySize());
		
		Company updatedCompany = companyRepository.save(company);
		
		return convertToResponseDTO(updatedCompany);
	}

	private CompanyResponseDTO convertToResponseDTO(Company company) {
		return new CompanyResponseDTO(
				company.getId(),
				company.getName(),
				company.getDescription(),
				company.getWebsite(),
				company.getLocation(),
				company.getIndustry(),
				company.getCompanySize()
				);
	}

}
