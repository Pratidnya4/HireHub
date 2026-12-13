package com.hirehub.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hirehub.dto.CompanyRequestDTO;
import com.hirehub.dto.CompanyResponseDTO;
import com.hirehub.service.CompanyService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

	private final CompanyService companyService;
	
	public CompanyController(CompanyService companyService) {
		this.companyService = companyService;
	}
	
	@PostMapping
	public ResponseEntity<CompanyResponseDTO> createCompany(@Valid @RequestBody CompanyRequestDTO dto){
		CompanyResponseDTO response = companyService.createCompany(dto);
		
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	@GetMapping("/{companyId}")
	public ResponseEntity<CompanyResponseDTO> getCompanyById(@PathVariable Long companyId){
		return ResponseEntity.ok(companyService.getCompanyById(companyId));
	}
	
	@GetMapping
	public ResponseEntity<List<CompanyResponseDTO>> getAllCompanies(){
		return ResponseEntity.ok(companyService.getAllCompanies());
	}
	
	@PutMapping("/{companyId}")
	public ResponseEntity<CompanyResponseDTO> updateCompany(@PathVariable Long companyId, @Valid @RequestBody CompanyRequestDTO dto){
		return ResponseEntity.ok(companyService.updateCompany(companyId, dto));
	}
}
