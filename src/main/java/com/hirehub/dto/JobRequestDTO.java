
package com.hirehub.dto;

import java.time.LocalDate;

import com.hirehub.enums.EmploymentType;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JobRequestDTO {

    @NotBlank(message = "Job title is required")
    @Size(max = 100, message = "Job title cannot exceed 100 characters")
    private String title;

    @NotBlank(message = "Job Description is required")
    @Size(max = 5000, message = "Job description cannot exceed 5000 characters")
    private String description;

    @Size(max = 5000, message = "Requirements cannot exceed 5000 characters")
    private String requirements;

    @NotBlank(message = "Job Location is required")
    @Size(max = 150, message = "Location cannot exceed 150 characters")
    private String location;

    @PositiveOrZero(message = "Minimum salary cannot be negative")
    private Double salaryMin;

    @PositiveOrZero(message = "Maximum salary cannot be negative")
    private Double salaryMax;

    @PositiveOrZero(message = "Experience cannot be negative")
    private Integer experienceRequired;

    @NotNull(message = "Employment Type is required")
    private EmploymentType employmentType;

    @Size(max = 1000, message = "Skills cannot exceed 1000 characters")
    private String skills;

    @FutureOrPresent(message = "Deadline cannot be in the past")
    private LocalDate deadline;

    @NotNull(message = "Company ID is required")
    @Positive(message = "Company ID must be greater than zero")
    private Long companyId;
}
