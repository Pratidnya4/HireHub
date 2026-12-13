
package com.hirehub.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import com.hirehub.dto.CandidateRequestDTO;
import com.hirehub.dto.CandidateResponseDTO;
import com.hirehub.service.CandidateService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping("/user/{userId}")
    public CandidateResponseDTO createCandidateProfile(
            @PathVariable Long userId,
            @RequestBody CandidateRequestDTO dto,
            @Valid @AuthenticationPrincipal Jwt jwt,
            Authentication authentication) {

        Long loggedInUserId =
                Long.valueOf(jwt.getClaimAsString("userId"));

        boolean admin = isAdmin(authentication);

        return candidateService.createCandidateProfile(
                userId, loggedInUserId, admin, dto);
    }

    @GetMapping("/{candidateId}")
    public CandidateResponseDTO getCandidateProfile(
            @PathVariable Long candidateId,
            @AuthenticationPrincipal Jwt jwt,
            Authentication authentication) {

        Long loggedInUserId =
                Long.valueOf(jwt.getClaimAsString("userId"));

        boolean admin = isAdmin(authentication);

        return candidateService.getCandidateProfile(
                candidateId, loggedInUserId, admin);
    }

    @PutMapping("/{candidateId}")
    public CandidateResponseDTO updateCandidateProfile(
            @PathVariable Long candidateId,
            @Valid @RequestBody CandidateRequestDTO dto,
             @AuthenticationPrincipal Jwt jwt,
            Authentication authentication) {

        Long loggedInUserId =
                Long.valueOf(jwt.getClaimAsString("userId"));

        boolean admin = isAdmin(authentication);

        return candidateService.updateCandidateProfile(
                candidateId, loggedInUserId, admin, dto);
    }

    private boolean isAdmin(Authentication authentication) {
        return authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch("ROLE_ADMIN"::equals);
    }
}
