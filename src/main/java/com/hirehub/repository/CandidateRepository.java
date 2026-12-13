package com.hirehub.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hirehub.entity.Candidate;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {

	Optional<Candidate> findByUserId(Long userId);
	
	boolean existsByUserId(Long userId);
}
