package com.hirehub.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.hirehub.entity.Job;
import com.hirehub.enums.EmploymentType;
import com.hirehub.enums.JobStatus;

public interface JobRepository extends JpaRepository<Job, Long>{

	List<Job> findByTitleContainingIgnoreCase(String title);
	
	List<Job> findByLocationIgnoreCase(String location);

    List<Job> findByStatus(JobStatus status);

    List<Job> findByEmploymentType(EmploymentType employmentType);

    List<Job> findByCompanyId(Long companyId);
    
    Page<Job> findAll(Pageable pageable);

    Page<Job> findByStatus(JobStatus status, Pageable pageable);

    Page<Job> findByEmploymentType(
            EmploymentType employmentType, Pageable pageable);

    Page<Job> findByCompanyId(Long companyId, Pageable pageable);
}
