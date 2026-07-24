package jobagent.ai;

import jobagent.matching.dto.JobMatchAnalysis;

public interface AiJobMatcher {

    JobMatchAnalysis analyze(
            String candidateProfile,
            String jobPosting
    );
}