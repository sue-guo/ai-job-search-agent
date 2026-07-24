package jobagent.matching.dto;

import java.util.List;

/**
 * AI analysis result for a Job Posting
 * @param requiredSkillsMatch
 * @param technicalMatch
 * @param careerMatch
 * @param locationMatch
 * @param governmentMatch
 * @param growthPotential
 * @param matchedSkills
 * @param missingSkills
 * @param transferableSkills
 * @param redFlags
 * @param reasoning
 * @param coverLetterRequired
 */
public record JobMatchAnalysis(

        Integer requiredSkillsMatch,

        Integer technicalMatch,

        Integer careerMatch,

        Integer locationMatch,

        Integer governmentMatch,

        Integer growthPotential,

        List<String> matchedSkills,

        List<String> missingSkills,

        List<String> transferableSkills,

        List<String> redFlags,

        String reasoning,

        String recommendedResume,

        Boolean coverLetterRequired
) {
}