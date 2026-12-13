
package com.hirehub.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import com.hirehub.dto.JobRequestDTO;
import com.hirehub.dto.JobResponseDTO;
import com.hirehub.entity.Company;
import com.hirehub.entity.Job;
import com.hirehub.entity.Recruiter;
import com.hirehub.enums.EmploymentType;
import com.hirehub.enums.JobStatus;
import com.hirehub.exception.ResourceNotFoundException;
import com.hirehub.repository.CompanyRepository;
import com.hirehub.repository.JobRepository;
import com.hirehub.repository.RecruiterRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final CompanyRepository companyRepository;
    private final RecruiterRepository recruiterRepository;

    @Override
    public JobResponseDTO createJob(
            JobRequestDTO dto, Long loggedInUserId, String role) {

        if (!"ADMIN".equals(role) && !"RECRUITER".equals(role)) {
            throw new AccessDeniedException(
                    "Only recruiters and admins can create jobs");
        }

        if (dto.getSalaryMin() != null
                && dto.getSalaryMax() != null
                && dto.getSalaryMin() > dto.getSalaryMax()) {

            throw new IllegalArgumentException(
                    "Minimum salary cannot be greater than maximum salary");
        }

        Company company = companyRepository.findById(dto.getCompanyId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Company not found with id: " + dto.getCompanyId()));

        if ("RECRUITER".equals(role)) {
            Long recruiterCompanyId =
                    findRecruiterCompanyId(loggedInUserId);

            if (!company.getId().equals(recruiterCompanyId)) {
                throw new AccessDeniedException(
                        "You can create jobs only for your own company");
            }
        }

        Job job = new Job();

        job.setTitle(dto.getTitle());
        job.setDescription(dto.getDescription());
        job.setRequirements(dto.getRequirements());
        job.setLocation(dto.getLocation());
        job.setSalaryMin(dto.getSalaryMin());
        job.setSalaryMax(dto.getSalaryMax());
        job.setExperienceRequired(dto.getExperienceRequired());
        job.setEmploymentType(dto.getEmploymentType());
        job.setSkills(dto.getSkills());
        job.setDeadline(dto.getDeadline());
        job.setCompany(company);
        job.setStatus(JobStatus.DRAFT);

        Job savedJob = jobRepository.save(job);

        return convertToResponseDTO(savedJob);
    }

    @Override
    public JobResponseDTO getJobById(Long jobId) {

        Job job = findJob(jobId);

        return convertToResponseDTO(job);
    }

    @Override
    public List<JobResponseDTO> getAllJobs() {

        return jobRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    public JobResponseDTO updateJob(
            Long jobId,
            JobRequestDTO dto,
            Long loggedInUserId,
            String role) {

        if (!"ADMIN".equals(role) && !"RECRUITER".equals(role)) {
            throw new AccessDeniedException(
                    "Only recruiters and admins can update jobs");
        }

        if (dto.getSalaryMin() != null
                && dto.getSalaryMax() != null
                && dto.getSalaryMin() > dto.getSalaryMax()) {

            throw new IllegalArgumentException(
                    "Minimum salary cannot be greater than maximum salary");
        }

        Job job = findJob(jobId);

        checkJobOwnership(job, loggedInUserId, role);

        Company company = companyRepository.findById(dto.getCompanyId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Company not found with id: " + dto.getCompanyId()));

        if ("RECRUITER".equals(role)) {
            Long recruiterCompanyId =
                    findRecruiterCompanyId(loggedInUserId);

            if (!company.getId().equals(recruiterCompanyId)) {
                throw new AccessDeniedException(
                        "You cannot assign a job to another company");
            }
        }

        job.setTitle(dto.getTitle());
        job.setDescription(dto.getDescription());
        job.setRequirements(dto.getRequirements());
        job.setLocation(dto.getLocation());
        job.setSalaryMin(dto.getSalaryMin());
        job.setSalaryMax(dto.getSalaryMax());
        job.setExperienceRequired(dto.getExperienceRequired());
        job.setEmploymentType(dto.getEmploymentType());
        job.setSkills(dto.getSkills());
        job.setDeadline(dto.getDeadline());
        job.setCompany(company);

        Job updatedJob = jobRepository.save(job);

        return convertToResponseDTO(updatedJob);
    }

    @Override
    public void deleteJob(
            Long jobId, Long loggedInUserId, String role) {

        if (!"ADMIN".equals(role) && !"RECRUITER".equals(role)) {
            throw new AccessDeniedException(
                    "Only recruiters and admins can delete jobs");
        }

        Job job = findJob(jobId);

        checkJobOwnership(job, loggedInUserId, role);

        jobRepository.delete(job);
    }

    @Override
    public List<JobResponseDTO> searchJobsByTitle(String title) {

        return jobRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    public List<JobResponseDTO> searchJobsByLocation(String location) {

        return jobRepository.findByLocationIgnoreCase(location)
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    public List<JobResponseDTO> getJobsByStatus(JobStatus status) {

        return jobRepository.findByStatus(status)
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    public List<JobResponseDTO> getJobsByEmploymentType(
            EmploymentType employmentType) {

        return jobRepository.findByEmploymentType(employmentType)
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    public JobResponseDTO updateJobStatus(
            Long jobId,
            JobStatus status,
            Long loggedInUserId,
            String role) {

        if (!"ADMIN".equals(role) && !"RECRUITER".equals(role)) {
            throw new AccessDeniedException(
                    "Only recruiters and admins can update job status");
        }

        Job job = findJob(jobId);

        checkJobOwnership(job, loggedInUserId, role);

        job.setStatus(status);

        Job updatedJob = jobRepository.save(job);

        return convertToResponseDTO(updatedJob);
    }

    private Job findJob(Long jobId) {

        return jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Job not found with id: " + jobId));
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

    private void checkJobOwnership(
            Job job, Long loggedInUserId, String role) {

        if ("ADMIN".equals(role)) {
            return;
        }

        if ("RECRUITER".equals(role)) {

            Long recruiterCompanyId =
                    findRecruiterCompanyId(loggedInUserId);

            if (!job.getCompany().getId().equals(recruiterCompanyId)) {
                throw new AccessDeniedException(
                        "You cannot manage jobs belonging to another company");
            }

            return;
        }

        throw new AccessDeniedException("Access denied");
    }
    
    @Override
    public Page<JobResponseDTO> getAllJobs(Pageable pageable) {

        return jobRepository.findAll(pageable)
                .map(this::convertToResponseDTO);
    }

    private JobResponseDTO convertToResponseDTO(Job job) {

        return new JobResponseDTO(
                job.getId(),
                job.getTitle(),
                job.getDescription(),
                job.getRequirements(),
                job.getLocation(),
                job.getSalaryMin(),
                job.getSalaryMax(),
                job.getExperienceRequired(),
                job.getEmploymentType(),
                job.getStatus(),
                job.getSkills(),
                job.getPostedDate(),
                job.getDeadline(),
                job.getCompany().getId(),
                job.getCompany().getName());
    }
}
