package jobagent.job;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Job createJob(Job job) {

        if (jobRepository.existsByJobHash(
                job.getJobHash())) {

            throw new IllegalArgumentException(
                    "Job already exists"
            );
        }

        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() {

        return jobRepository.findAll();
    }

    public Job getJobById(Long id) {

        return jobRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Job not found: " + id
                        )
                );
    }
}
