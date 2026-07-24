package jobagent.candidate;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CandidateProfileService {

    private final CandidateProfileRepository
            candidateProfileRepository;

    public CandidateProfileService(
            CandidateProfileRepository candidateProfileRepository) {

        this.candidateProfileRepository =
                candidateProfileRepository;
    }

    public CandidateProfile getActiveProfile() {

        return candidateProfileRepository
                .findByActiveTrue()
                .orElseThrow(
                        () -> new IllegalStateException(
                                "No active candidate profile found"
                        )
                );
    }

    public CandidateProfile getProfileById(
            Long id) {

        return candidateProfileRepository
                .findById(id)
                .orElseThrow(
                        () -> new IllegalArgumentException(
                                "Candidate profile not found: "
                                        + id
                        )
                );
    }
}
