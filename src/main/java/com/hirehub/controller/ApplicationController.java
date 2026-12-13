
package com.hirehub.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import com.hirehub.dto.ApplicationRequestDTO;
import com.hirehub.dto.ApplicationResponseDTO;
import com.hirehub.enums.ApplicationStatus;
import com.hirehub.service.ApplicationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    @PostMapping("/candidate/{candidateId}/job/{jobId}")
    public ResponseEntity<ApplicationResponseDTO> applyForJob(
            @PathVariable Long candidateId,
            @PathVariable Long jobId,
            @Valid @RequestBody ApplicationRequestDTO dto,
            @AuthenticationPrincipal Jwt jwt,
            Authentication authentication) {

        Long userId = getUserId(jwt);
        String role = getRole(authentication);

        ApplicationResponseDTO response =
                applicationService.applyForJob(
                        candidateId, jobId, userId, role, dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{applicationId}")
    public ResponseEntity<ApplicationResponseDTO> getApplicationById(
            @PathVariable Long applicationId,
            @AuthenticationPrincipal Jwt jwt,
            Authentication authentication) {

        ApplicationResponseDTO response =
                applicationService.getApplicationById(
                        applicationId, getUserId(jwt),
                        getRole(authentication));

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ApplicationResponseDTO>> getAllApplication(
            @AuthenticationPrincipal Jwt jwt,
            Authentication authentication) {

        List<ApplicationResponseDTO> response =
                applicationService.getAllApplication(
                        getUserId(jwt), getRole(authentication));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/candidate/{candidateId}")
    public ResponseEntity<List<ApplicationResponseDTO>> getApplicationByCandidate(
            @PathVariable Long candidateId,
            @AuthenticationPrincipal Jwt jwt,
            Authentication authentication) {

        List<ApplicationResponseDTO> response =
                applicationService.getApplicationByCandidate(
                        candidateId, getUserId(jwt),
                        getRole(authentication));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<ApplicationResponseDTO>> getApplicationByJob(
            @PathVariable Long jobId,
            @AuthenticationPrincipal Jwt jwt,
            Authentication authentication) {

        List<ApplicationResponseDTO> response =
                applicationService.getApplicationByJob(
                        jobId, getUserId(jwt),
                        getRole(authentication));

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{applicationId}/status")
    public ResponseEntity<ApplicationResponseDTO> updateApplicationStatus(
            @PathVariable Long applicationId,
            @RequestParam ApplicationStatus status,
            @AuthenticationPrincipal Jwt jwt,
            Authentication authentication) {

        ApplicationResponseDTO response =
                applicationService.updateApplicationStatus(
                        applicationId, getUserId(jwt),
                        getRole(authentication), status);

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{applicationId}/withdrawn")
    public ResponseEntity<Void> withdrawApplication(
            @PathVariable Long applicationId,
            @AuthenticationPrincipal Jwt jwt,
            Authentication authentication) {

        applicationService.withdrawApplication(
                applicationId, getUserId(jwt),
                getRole(authentication));

        return ResponseEntity.noContent().build();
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
