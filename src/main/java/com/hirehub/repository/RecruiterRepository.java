package com.hirehub.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hirehub.entity.Recruiter;

public interface RecruiterRepository extends JpaRepository<Recruiter, Long>{

	Optional<Recruiter> findByUserId(Long userId);
	
	boolean existsByUserId(Long UserId);
}
