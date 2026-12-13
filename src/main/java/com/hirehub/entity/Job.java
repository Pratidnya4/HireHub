package com.hirehub.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.hirehub.enums.EmploymentType;
import com.hirehub.enums.JobStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="jobs")
@Getter
@Setter
@NoArgsConstructor

public class Job {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String title;
	
	@Column(nullable = false , length=3000)
	private String description;
	
	@Column(length = 1000)
	private String requirements;
	
	private String location;
	
	private Double salaryMin;
	
	private Double salaryMax;
	
	private Integer experienceRequired;
	
	@Enumerated(EnumType.STRING)
	private EmploymentType employmentType;
	
	@Enumerated(EnumType.STRING)
	private JobStatus status = JobStatus.DRAFT;
	
	@Column(length=1000)
	private String skills;
	
	private LocalDate postedDate;
	
	private LocalDate deadline;
	
	@ManyToOne
	@JoinColumn(name ="comapny_id", nullable = false)
	private Company company;
	
	private LocalDateTime createdAt;
	
	private LocalDateTime updatedAt;
}
