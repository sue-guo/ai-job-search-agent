package jobagent.job;

import jobagent.job.dto.CreateJobRequest;
import jobagent.job.dto.JobResponse;
import jobagent.job.dto.UpdateJobStatusRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(
            JobService jobService) {

        this.jobService =
                jobService;
    }

    @PostMapping
    public ResponseEntity<JobResponse>
    createJob(
            @Valid
            @RequestBody
            CreateJobRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        jobService.createJob(
                                request
                        )
                );
    }

    @GetMapping
    public ResponseEntity<List<JobResponse>>
    getAllJobs() {

        return ResponseEntity.ok(
                jobService.getAllJobs()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobResponse>
    getJob(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                jobService.getJobById(id)
        );
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<JobResponse>
    updateStatus(
            @PathVariable Long id,

            @Valid
            @RequestBody
            UpdateJobStatusRequest request) {

        return ResponseEntity.ok(
                jobService.updateStatus(
                        id,
                        request
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    deleteJob(
            @PathVariable Long id) {

        jobService.deleteJob(id);

        return ResponseEntity.noContent()
                .build();
    }
}