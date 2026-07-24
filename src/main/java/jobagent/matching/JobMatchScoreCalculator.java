package jobagent.matching;

import jobagent.matching.dto.JobMatchAnalysis;
import org.springframework.stereotype.Component;

/**
 * Calculates the overall score for a job match based on the analysis
 * and provides a recommendation based on the score.
 *
 * Required Skills Match30%
 * Technical Match      30%
 * Career Match         20%
 * Location Match       10%
 * Government Match      5%
 * Growth Potential      5%
 *
 */

@Component
public class JobMatchScoreCalculator {

    public int calculateOverallScore(
            JobMatchAnalysis analysis) {

        double score =

                analysis.requiredSkillsMatch()
                        * 0.30

                        + analysis.technicalMatch()
                        * 0.30

                        + analysis.careerMatch()
                        * 0.20

                        + analysis.locationMatch()
                        * 0.10

                        + analysis.governmentMatch()
                        * 0.05

                        + analysis.growthPotential()
                        * 0.05;

        return (int) Math.round(score);
    }

    public Recommendation calculateRecommendation(
            int score) {

        if (score >= 90) {
            return Recommendation
                    .STRONGLY_RECOMMEND;
        }

        if (score >= 80) {
            return Recommendation.APPLY;
        }

        if (score >= 65) {
            return Recommendation.CONSIDER;
        }

        return Recommendation.SKIP;
    }
}
