package jobagent.matching;

import jobagent.ai.AiJobMatcher;
import jobagent.ai.CandidateProfilePromptMapper;
import jobagent.ai.JobPromptMapper;
import jobagent.candidate.CandidateProfile;
import jobagent.candidate.CandidateProfileService;
import jobagent.common.JsonConverter;
import jobagent.common.exception.JobNotFoundException;
import jobagent.job.Job;
import jobagent.job.JobRepository;
import jobagent.matching.dto.JobMatchAnalysis;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class JobMatchService {

    private final JobRepository jobRepository;

    private final CandidateProfileService
            candidateProfileService;

    private final AiJobMatcher aiJobMatcher;

    private final JobMatchRepository
            jobMatchRepository;

    private final JobMatchScoreCalculator
            scoreCalculator;

    private final JsonConverter jsonConverter;

    private final JobPromptMapper jobPromptMapper;

    private final CandidateProfilePromptMapper
            candidateProfilePromptMapper;

    public JobMatchService(
            JobRepository jobRepository,
            CandidateProfileService candidateProfileService,
            AiJobMatcher aiJobMatcher,
            JobMatchRepository jobMatchRepository,
            JobMatchScoreCalculator scoreCalculator,
            JsonConverter jsonConverter,
            JobPromptMapper jobPromptMapper,
            CandidateProfilePromptMapper candidateProfilePromptMapper) {

        this.jobRepository =
                jobRepository;

        this.candidateProfileService =
                candidateProfileService;

        this.aiJobMatcher =
                aiJobMatcher;

        this.jobMatchRepository =
                jobMatchRepository;

        this.scoreCalculator =
                scoreCalculator;

        this.jsonConverter =
                jsonConverter;

        this.jobPromptMapper =
                jobPromptMapper;

        this.candidateProfilePromptMapper =
                candidateProfilePromptMapper;
    }

    public JobMatch analyzeJob(
            Long jobId) {

        Job job =
                jobRepository
                        .findById(jobId)
                        .orElseThrow(
                                () ->
                                        new JobNotFoundException(
                                                jobId
                                        )
                        );

        CandidateProfile profile =
                candidateProfileService
                        .getActiveProfile();

        String candidatePrompt =
                candidateProfilePromptMapper
                        .toPrompt(profile);

        String jobPrompt =
                jobPromptMapper
                        .toPrompt(job);

        JobMatchAnalysis analysis =
                aiJobMatcher.analyze(
                        candidatePrompt,
                        jobPrompt
                );

        int overallScore =
                scoreCalculator
                        .calculateOverallScore(
                                analysis
                        );

        Recommendation recommendation =
                scoreCalculator
                        .calculateRecommendation(
                                overallScore
                        );

        JobMatch match =
                jobMatchRepository
                        .findByJobId(jobId)
                        .orElseGet(
                                JobMatch::new
                        );

        match.setJob(job);

        match.setOverallScore(
                overallScore
        );

        match.setRequiredSkillsMatch(
                analysis.requiredSkillsMatch()
        );

        match.setTechnicalMatch(
                analysis.technicalMatch()
        );

        match.setCareerMatch(
                analysis.careerMatch()
        );

        match.setLocationMatch(
                analysis.locationMatch()
        );

        match.setGovernmentMatch(
                analysis.governmentMatch()
        );

        match.setGrowthPotential(
                analysis.growthPotential()
        );

        match.setRecommendation(
                recommendation
        );

        match.setMatchedSkills(
                jsonConverter.toJson(
                        analysis.matchedSkills()
                )
        );

        match.setMissingSkills(
                jsonConverter.toJson(
                        analysis.missingSkills()
                )
        );

        match.setTransferableSkills(
                jsonConverter.toJson(
                        analysis.transferableSkills()
                )
        );

        match.setRedFlags(
                jsonConverter.toJson(
                        analysis.redFlags()
                )
        );

        match.setReasoning(
                analysis.reasoning()
        );

        match.setRecommendedResume(
                analysis.recommendedResume()
        );

        match.setCoverLetterRequired(
                analysis.coverLetterRequired()
        );

        return jobMatchRepository.save(
                match
        );
    }
}