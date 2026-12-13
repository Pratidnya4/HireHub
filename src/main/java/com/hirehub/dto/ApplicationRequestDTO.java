
package com.hirehub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApplicationRequestDTO {

    @Size(max = 3000, message = "Cover letter cannot exceed 3000 characters")
    private String coverLetter;

    @NotBlank(message = "Resume URL is required")
    @Size(max = 2048, message = "Resume URL cannot exceed 2048 characters")
    @Pattern(
        regexp = "^https?://.+",
        message = "Resume URL must start with http:// or https://"
    )
    private String resumeUrl;
}
