
package com.hirehub.service;

import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import com.hirehub.dto.ApplicationRequestDTO;
import com.hirehub.dto.ApplicationResponseDTO;
import com.hirehub.entity.Application;
import com.hirehub.entity.Candidate;
import com.hirehub.entity.Job;
import com.hirehub.entity.Recruiter;
import com.hirehub.enums.ApplicationStatus;
import com.hirehub.enums.JobStatus;
import com.hirehub.exception.DuplicateResourceException;
import com.hirehub.exception.ResourceNotFoundException;
import com.hirehub.repository.ApplicationRepository;
import com.hirehub.repository.CandidateRepository;
import com.hirehub.repository.JobRepository;
import com.hirehub.repository.RecruiterRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final CandidateRepository candidateRepository;
    private final JobRepository jobRepository;
    private final RecruiterRepository recruiterRepository;

    @Override
    public ApplicationResponseDTO applyForJob(
            Long candidateId,
            Long jobId,
            Long loggedInUserId,
            String role,
            ApplicationRequestDTO dto) {

        if (!"CANDIDATE".equals(role)) {
            throw new AccessDeniedException(
                    "Only candidates can apply for jobs");
        }

        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Candidate not found with id: " + candidateId));

        if (!candidate.getUser().getId().equals(loggedInUserId)) {
            throw new AccessDeniedException(
                    "You can apply only using your own candidate profile");
        }

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Job not found with id: " + jobId));

        if (job.getStatus() != JobStatus.OPEN) {
            throw new IllegalArgumentException(
                    "You can only apply for open jobs");
        }

        if (applicationRepository.existsByCandidateIdAndJobId(
                candidateId, jobId)) {
            throw new DuplicateResourceException(
                    "You have already applied for this job");
        }

        Application application = new Application();
        application.setCandidate(candidate);
        application.setJob(job);
        application.setCoverLetter(dto.getCoverLetter());
        application.setResumeUrl(dto.getResumeUrl());
        application.setStatus(ApplicationStatus.APPLIED);

        return convertToResponseDTO(
                applicationRepository.save(application));
    }

    @Override
    public ApplicationResponseDTO getApplicationById(
            Long applicationId,
            Long loggedInUserId,
            String role) {

        Application application = findApplication(applicationId);

        checkApplicationAccess(application, loggedInUserId, role);

        return convertToResponseDTO(application);
    }

    @Override
    public List<ApplicationResponseDTO> getAllApplication(
            Long loggedInUserId,
            String role) {

        if ("ADMIN".equals(role)) {
            return applicationRepository.findAll()
                    .stream()
                    .map(this::convertToResponseDTO)
                    .toList();
        }

        if ("CANDIDATE".equals(role)) {
            Candidate candidate = findCandidateByUserId(loggedInUserId);

            return applicationRepository.findByCandidateId(candidate.getId())
                    .stream()
                    .map(this::convertToResponseDTO)
                    .toList();
        }

        if ("RECRUITER".equals(role)) {
            Long companyId = findRecruiterCompanyId(loggedInUserId);

            return applicationRepository.findAll()
                    .stream()
                    .filter(app -> app.getJob().getCompany()
                            .getId().equals(companyId))
                    .map(this::convertToResponseDTO)
                    .toList();
        }

        throw new AccessDeniedException("Access denied");
    }

    @Override
    public List<ApplicationResponseDTO> getApplicationByCandidate(
            Long candidateId,
            Long loggedInUserId,
            String role) {

        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Candidate not found with id: " + candidateId));

        if (!"ADMIN".equals(role) &&
                !("CANDIDATE".equals(role) &&
                  candidate.getUser().getId().equals(loggedInUserId))) {

            throw new AccessDeniedException(
                    "You cannot access another candidate's applications");
        }

        return applicationRepository.findByCandidateId(candidateId)
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    public List<ApplicationResponseDTO> getApplicationByJob(
            Long jobId,
            Long loggedInUserId,
            String role) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Job not found with id: " + jobId));

        if ("RECRUITER".equals(role)) {
            Long companyId = findRecruiterCompanyId(loggedInUserId);

            if (!job.getCompany().getId().equals(companyId)) {
                throw new AccessDeniedException(
                        "You cannot view applications for another company's jobs");
            }

        } else if (!"ADMIN".equals(role)) {
            throw new AccessDeniedException(
                    "You cannot access applications for this job");
        }

        return applicationRepository.findByJobId(jobId)
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    public ApplicationResponseDTO updateApplicationStatus(
            Long applicationId,
            Long loggedInUserId,
            String role,
            ApplicationStatus status) {

        Application application = findApplication(applicationId);

        if ("RECRUITER".equals(role)) {
            checkRecruiterJobAccess(application, loggedInUserId);

        } else if (!"ADMIN".equals(role)) {
            throw new AccessDeniedException(
                    "Only recruiters and admins can update application status");
        }

        application.setStatus(status);

        return convertToResponseDTO(
                applicationRepository.save(application));
    }

    @Override
    public void withdrawApplication(
            Long applicationId,
            Long loggedInUserId,
            String role) {

        Application application = findApplication(applicationId);

        if ("CANDIDATE".equals(role)) {

            if (!application.getCandidate().getUser().getId()
                    .equals(loggedInUserId)) {
                throw new AccessDeniedException(
                        "You can withdraw only your own application");
            }

        } else if (!"ADMIN".equals(role)) {
            throw new AccessDeniedException(
                    "Only candidates and admins can withdraw applications");
        }

        if (application.getStatus() == ApplicationStatus.WITHDRAWN) {
            throw new IllegalArgumentException(
                    "Application is already withdrawn");
        }

        application.setStatus(ApplicationStatus.WITHDRAWN);
        applicationRepository.save(application);
    }

    private Application findApplication(Long applicationId) {

        return applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Application not found with id: " + applicationId));
    }

    private Candidate findCandidateByUserId(Long userId) {

        return candidateRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Candidate profile not found for user id: " + userId));
    }

    private Long findRecruiterCompanyId(Long userId) {

        Recruiter recruiter = recruiterRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Recruiter profile not found for user id: " + userId));

        if (recruiter.getCompany() == null) {
            throw new ResourceNotFoundException(
                    "Recruiter is not associated with a company");
        }

        return recruiter.getCompany().getId();
    }

    private void checkApplicationAccess(
            Application application,
            Long loggedInUserId,
            String role) {

        if ("ADMIN".equals(role)) {
            return;
        }

        if ("CANDIDATE".equals(role)) {

            if (!application.getCandidate().getUser().getId()
                    .equals(loggedInUserId)) {
                throw new AccessDeniedException(
                        "You cannot access another candidate's application");
            }

            return;
        }

        if ("RECRUITER".equals(role)) {
            checkRecruiterJobAccess(application, loggedInUserId);
            return;
        }

        throw new AccessDeniedException("Access denied");
    }

    private void checkRecruiterJobAccess(
            Application application,
            Long loggedInUserId) {

        Long companyId = findRecruiterCompanyId(loggedInUserId);

        if (!application.getJob().getCompany().getId()
                .equals(companyId)) {
            throw new AccessDeniedException(
                    "You cannot access applications for another company's jobs");
        }
    }

    private ApplicationResponseDTO convertToResponseDTO(
            Application application) {

        return new ApplicationResponseDTO(
                application.getId(),
                application.getCandidate().getId(),
                application.getCandidate().getUser().getName(),
                application.getJob().getId(),
                application.getJob().getTitle(),
                application.getCoverLetter(),
                application.getResumeUrl(),
                application.getStatus(),
                application.getAppliedAt(),
                application.getUpdatedAt());
    }
}
