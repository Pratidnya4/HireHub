
package com.hirehub.service;

import com.hirehub.dto.CandidateRequestDTO;
import com.hirehub.dto.CandidateResponseDTO;

public interface CandidateService {

    CandidateResponseDTO createCandidateProfile(
            Long userId,
            Long loggedInUserId,
            boolean isAdmin,
            CandidateRequestDTO dto);

    CandidateResponseDTO getCandidateProfile(
            Long candidateId,
            Long loggedInUserId,
            boolean isAdmin);

    CandidateResponseDTO updateCandidateProfile(
            Long candidateId,
            Long loggedInUserId,
            boolean isAdmin,
            CandidateRequestDTO dto);
}
