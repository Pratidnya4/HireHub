package com.hirehub.repository;

import com.hirehub.entity.Application;
import com.hirehub.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository
        extends JpaRepository<Application, Long> {

    List<Application> findByCandidateId(Long candidateId);

    List<Application> findByJobId(Long jobId);

    List<Application> findByCandidateIdAndStatus(
            Long candidateId,
            ApplicationStatus status
    );

    boolean existsByCandidateIdAndJobId(
            Long candidateId,
            Long jobId
    );

    long countByJobId(Long jobId);
}