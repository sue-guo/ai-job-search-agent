package jobagent.matching;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
public class JobMatchController {

    private final JobMatchService jobMatchService;

    public JobMatchController(
            JobMatchService jobMatchService) {

        this.jobMatchService =
                jobMatchService;
    }

    @PostMapping("/{jobId}/analyze")
    public ResponseEntity<JobMatch> analyzeJob(
            @PathVariable Long jobId) {

        return ResponseEntity.ok(
                jobMatchService.analyzeJob(
                        jobId
                )
        );
    }
}
