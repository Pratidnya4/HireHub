package com.hirehub.service;

import java.util.List;

import com.hirehub.dto.CompanyRequestDTO;
import com.hirehub.dto.CompanyResponseDTO;

public interface CompanyService {

	CompanyResponseDTO createCompany(CompanyRequestDTO dto);

    CompanyResponseDTO getCompanyById(Long companyId);

    List<CompanyResponseDTO> getAllCompanies();

    CompanyResponseDTO updateCompany(Long companyId, CompanyRequestDTO dto);
}
