package jobagent.job;

import jobagent.common.JobHashGenerator;
import jobagent.common.exception.DuplicateJobException;
import jobagent.common.exception.JobNotFoundException;
import jobagent.job.dto.CreateJobRequest;
import jobagent.job.dto.JobResponse;
import jobagent.job.dto.UpdateJobStatusRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class JobService {

    private final JobRepository jobRepository;

    public JobService(
            JobRepository jobRepository) {

        this.jobRepository =
                jobRepository;
    }

    public JobResponse createJob(
            CreateJobRequest request) {

        String jobHash =
                JobHashGenerator.generate(
                        request.title(),
                        request.company(),
                        request.jobUrl()
                );

        if (jobRepository
                .existsByJobHash(jobHash)) {

            throw new DuplicateJobException(
                    "This job already exists"
            );
        }

        Job job = new Job();

        job.setTitle(request.title());
        job.setCompany(request.company());
        job.setLocation(request.location());
        job.setWorkMode(request.workMode());
        job.setJobUrl(request.jobUrl());
        job.setSource(request.source());
        job.setDescription(request.description());
        job.setPostedDate(request.postedDate());
        job.setJobHash(jobHash);

        Job savedJob =
                jobRepository.save(job);

        return toResponse(savedJob);
    }

    @Transactional(readOnly = true)
    public List<JobResponse> getAllJobs() {

        return jobRepository
                .findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public JobResponse getJobById(
            Long id) {

        Job job =
                jobRepository
                        .findById(id)
                        .orElseThrow(
                                () ->
                                        new JobNotFoundException(
                                                id
                                        )
                        );

        return toResponse(job);
    }

    public JobResponse updateStatus(
            Long id,
            UpdateJobStatusRequest request) {

        Job job =
                jobRepository
                        .findById(id)
                        .orElseThrow(
                                () ->
                                        new JobNotFoundException(
                                                id
                                        )
                        );

        job.setStatus(
                request.status()
        );

        return toResponse(
                jobRepository.save(job)
        );
    }

    public void deleteJob(Long id) {

        if (!jobRepository.existsById(id)) {

            throw new JobNotFoundException(id);
        }

        jobRepository.deleteById(id);
    }

    private JobResponse toResponse(
            Job job) {

        return new JobResponse(

                job.getId(),
                job.getTitle(),
                job.getCompany(),
                job.getLocation(),
                job.getWorkMode(),
                job.getJobUrl(),
                job.getSource(),
                job.getDescription(),
                job.getPostedDate(),
                job.getDiscoveredDate(),
                job.getStatus(),
                job.getCreatedAt()
        );
    }
}