package jobagent.ai;

import jobagent.candidate.CandidateProfile;
import org.springframework.stereotype.Component;

@Component
public class CandidateProfilePromptMapper {

    public String toPrompt(
            CandidateProfile profile) {

        return """
                CANDIDATE PROFILE

                Profile Name:
                %s

                Candidate Information:
                %s
                """.formatted(
                profile.getName(),
                profile.getProfileJson()
        );
    }
}
