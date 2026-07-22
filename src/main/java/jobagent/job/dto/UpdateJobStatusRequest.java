package jobagent.job.dto;


import jobagent.job.JobStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateJobStatusRequest(

        @NotNull(message = "Status is required")
        JobStatus status
) {
}
