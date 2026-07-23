package jobagent.job.dto;

import jobagent.job.JobStatus;

import java.time.LocalDateTime;

public record JobResponse(

        Long id,

        String title,

        String company,

        String location,

        String workMode,

        String jobUrl,

        String source,

        String description,

        LocalDateTime postedDate,

        LocalDateTime discoveredDate,

        JobStatus status,

        LocalDateTime createdAt
) {
}