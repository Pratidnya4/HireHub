package com.hirehub.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hirehub.dto.RecruiterRequestDTO;
import com.hirehub.dto.RecruiterResponseDTO;
import com.hirehub.service.RecruiterService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {

	private final RecruiterService recruiterService;
	
	public RecruiterController(RecruiterService recruiterService) {
		this.recruiterService = recruiterService;
	}
	
	@PostMapping("/user/{userId}")
	public ResponseEntity<RecruiterResponseDTO> createRecruiter(@PathVariable Long userId, @Valid @RequestBody RecruiterRequestDTO dto){
		
		RecruiterResponseDTO response = recruiterService.createRecruiter(userId, dto);
		
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	@GetMapping("/{recruiterId}")
	public ResponseEntity<RecruiterResponseDTO> getRecruiterById(@PathVariable Long recruiterId){
		
		RecruiterResponseDTO response = recruiterService.getRecruiterById(recruiterId);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("/{recruiterId}")
	public ResponseEntity<RecruiterResponseDTO> updateRecruiter(@PathVariable Long recruiterId, @Valid @RequestBody RecruiterRequestDTO dto){
		
		RecruiterResponseDTO response = recruiterService.updateRecruiter(recruiterId, dto);
		return ResponseEntity.ok(response);
	}
}
