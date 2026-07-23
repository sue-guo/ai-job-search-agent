package jobagent.job.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record CreateJobRequest(

        @NotBlank(message = "Job title is required")
        String title,

        @NotBlank(message = "Company is required")
        String company,

        String location,

        String workMode,

        @NotBlank(message = "Job URL is required")
        @Size(max = 1000)
        String jobUrl,

        @NotBlank(message = "Source is required")
        String source,

        String description,

        LocalDateTime postedDate
) {
}
