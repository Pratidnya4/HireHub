
package com.hirehub.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hirehub.dto.JobRequestDTO;
import com.hirehub.dto.JobResponseDTO;
import com.hirehub.enums.EmploymentType;
import com.hirehub.enums.JobStatus;
import com.hirehub.service.JobService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;

    @PostMapping
    public ResponseEntity<JobResponseDTO> createJob(
            @Valid @RequestBody JobRequestDTO dto,
            @AuthenticationPrincipal Jwt jwt,
            Authentication authentication) {

        JobResponseDTO response = jobService.createJob(
                dto,
                getUserId(jwt),
                getRole(authentication));

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{jobId}")
    public ResponseEntity<JobResponseDTO> getJobById(
            @PathVariable Long jobId) {

        return ResponseEntity.ok(jobService.getJobById(jobId));
    }

    @GetMapping
    public ResponseEntity<Page<JobResponseDTO>> getAllJobs(
            @PageableDefault(size = 5, sort = "postedDate",
                    direction = Sort.Direction.DESC) Pageable pageable) {

        return ResponseEntity.ok(jobService.getAllJobs(pageable));
    }
    
    @PutMapping("/{jobId}")
    public ResponseEntity<JobResponseDTO> updateJob(
            @PathVariable Long jobId,
            @Valid @RequestBody JobRequestDTO dto,
            @AuthenticationPrincipal Jwt jwt,
            Authentication authentication) {

        return ResponseEntity.ok(jobService.updateJob(
                jobId, dto, getUserId(jwt), getRole(authentication)));
    }

    @DeleteMapping("/{jobId}")
    public ResponseEntity<Void> deleteJob(
            @PathVariable Long jobId,
            @AuthenticationPrincipal Jwt jwt,
            Authentication authentication) {

        jobService.deleteJob(
                jobId, getUserId(jwt), getRole(authentication));

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/title")
    public ResponseEntity<List<JobResponseDTO>> searchJobsByTitle(
            @RequestParam String title) {
        return ResponseEntity.ok(jobService.searchJobsByTitle(title));
    }

    @GetMapping("/search/location")
    public ResponseEntity<List<JobResponseDTO>> searchJobsByLocation(
            @RequestParam String location) {
        return ResponseEntity.ok(jobService.searchJobsByLocation(location));
    }

    @GetMapping("/filter/status")
    public ResponseEntity<List<JobResponseDTO>> getJobsByStatus(
            @RequestParam JobStatus status) {
        return ResponseEntity.ok(jobService.getJobsByStatus(status));
    }

    @GetMapping("/filter/employment-type")
    public ResponseEntity<List<JobResponseDTO>> getJobsByEmploymentType(
            @RequestParam EmploymentType employmentType) {
        return ResponseEntity.ok(
                jobService.getJobsByEmploymentType(employmentType));
    }

    @PatchMapping("/{jobId}/status")
    public ResponseEntity<JobResponseDTO> updateJobStatus(
            @PathVariable Long jobId,
            @RequestParam JobStatus status,
            @AuthenticationPrincipal Jwt jwt,
            Authentication authentication) {

        return ResponseEntity.ok(jobService.updateJobStatus(
                jobId, status, getUserId(jwt), getRole(authentication)));
    }

    private Long getUserId(Jwt jwt) {
        return Long.valueOf(jwt.getClaimAsString("userId"));
    }

    private String getRole(Authentication authentication) {
        return authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .filter(authority -> authority.startsWith("ROLE_"))
                .map(authority -> authority.substring(5))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException("User role not found"));
    }
}
