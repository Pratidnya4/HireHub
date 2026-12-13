
package com.hirehub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CandidateRequestDTO {

    @NotBlank(message = "Phone number is required")
    @Pattern(
        regexp = "^[6-9][0-9]{9}$",
        message = "Enter a valid 10-digit Indian phone number"
    )
    private String phone;

    @NotBlank(message = "Location is required")
    @Size(max = 150, message = "Location cannot exceed 150 characters")
    private String location;

    @NotBlank(message = "Skills are required")
    @Size(max = 1000, message = "Skills cannot exceed 1000 characters")
    private String skills;

    @PositiveOrZero(message = "Experience cannot be negative")
    private Integer experience;

    @Size(max = 200, message = "Education cannot exceed 200 characters")
    private String education;

    @Size(max = 1000, message = "Bio cannot exceed 1000 characters")
    private String bio;
}
