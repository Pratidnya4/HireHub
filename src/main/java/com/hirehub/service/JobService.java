
package com.hirehub.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.hirehub.dto.JobRequestDTO;
import com.hirehub.dto.JobResponseDTO;
import com.hirehub.enums.EmploymentType;
import com.hirehub.enums.JobStatus;

public interface JobService {

    JobResponseDTO createJob(
            JobRequestDTO dto, Long loggedInUserId, String role);

    JobResponseDTO getJobById(Long jobId);

    List<JobResponseDTO> getAllJobs();

    JobResponseDTO updateJob(
            Long jobId, JobRequestDTO dto,
            Long loggedInUserId, String role);

    void deleteJob(
            Long jobId, Long loggedInUserId, String role);

    List<JobResponseDTO> searchJobsByTitle(String title);

    List<JobResponseDTO> searchJobsByLocation(String location);

    List<JobResponseDTO> getJobsByStatus(JobStatus status);

    List<JobResponseDTO> getJobsByEmploymentType(
            EmploymentType employmentType);

    JobResponseDTO updateJobStatus(
            Long jobId, JobStatus status,
            Long loggedInUserId, String role);
    
    
    Page<JobResponseDTO> getAllJobs(Pageable pageable);
}
