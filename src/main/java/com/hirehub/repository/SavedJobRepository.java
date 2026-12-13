package com.hirehub.repository;

import com.hirehub.entity.Savedjob;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SavedJobRepository
        extends JpaRepository<Savedjob, Long> {

    List<Savedjob> findByCandidateId(Long candidateId);

    boolean existsByCandidateIdAndJobId(
            Long candidateId,
            Long jobId
    );

    Optional<Savedjob> findByCandidateIdAndJobId(
            Long candidateId,
            Long jobId
    );

    void deleteByCandidateIdAndJobId(
            Long candidateId,
            Long jobId
    );
}