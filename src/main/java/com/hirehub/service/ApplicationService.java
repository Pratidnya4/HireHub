
package com.hirehub.service;

import java.util.List;

import com.hirehub.dto.ApplicationRequestDTO;
import com.hirehub.dto.ApplicationResponseDTO;
import com.hirehub.enums.ApplicationStatus;

public interface ApplicationService {

    ApplicationResponseDTO applyForJob(
            Long candidateId, Long jobId,
            Long loggedInUserId, String role,
            ApplicationRequestDTO dto);

    ApplicationResponseDTO getApplicationById(
            Long applicationId, Long loggedInUserId, String role);

    List<ApplicationResponseDTO> getAllApplication(
            Long loggedInUserId, String role);

    List<ApplicationResponseDTO> getApplicationByCandidate(
            Long candidateId, Long loggedInUserId, String role);

    List<ApplicationResponseDTO> getApplicationByJob(
            Long jobId, Long loggedInUserId, String role);

    ApplicationResponseDTO updateApplicationStatus(
            Long applicationId, Long loggedInUserId,
            String role, ApplicationStatus status);

    void withdrawApplication(
            Long applicationId, Long loggedInUserId, String role);
}
