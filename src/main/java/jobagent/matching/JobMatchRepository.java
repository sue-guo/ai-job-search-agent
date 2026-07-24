package jobagent.matching;


import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JobMatchRepository
        extends JpaRepository<JobMatch, Long> {

    Optional<JobMatch> findByJobId(
            Long jobId
    );

    boolean existsByJobId(
            Long jobId
    );
}