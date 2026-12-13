package com.hirehub.entity;

import java.time.LocalDateTime;

import com.hirehub.enums.ApplicationStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="applications", uniqueConstraints = {@UniqueConstraint(columnNames = {"candidate_id","job_id"})})
@Getter
@Setter
@NoArgsConstructor
public class Application {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="candidate_id", nullable = false)
	private Candidate candidate;
	
	@ManyToOne
	@JoinColumn(name="job_id", nullable = false)
	private Job job;
	
	@Column(length = 2000)
	private String coverLetter;
	
	private String resumeUrl;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private ApplicationStatus status = ApplicationStatus.APPLIED;
	
	private LocalDateTime appliedAt;
	
	private LocalDateTime updatedAt;
	
	@PrePersist
	protected void onCreate() {
		appliedAt = LocalDateTime.now();
		updatedAt = LocalDateTime.now();
	}
	
	@PreUpdate
	protected void onUpdate() {
		updatedAt = LocalDateTime.now();
	}
}
