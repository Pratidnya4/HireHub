package com.hirehub.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hirehub.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {

	List<Company> findByNameContainingIgnoreCase(String name);
	
	List<Company> findByLocationIgnoreCase(String location);
}
