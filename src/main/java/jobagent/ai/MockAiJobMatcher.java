package jobagent.ai;

import jobagent.matching.dto.JobMatchAnalysis;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile("mock-ai")
public class MockAiJobMatcher
        implements AiJobMatcher {

    @Override
    public JobMatchAnalysis analyze(
            String candidateProfile,
            String jobPosting) {

        return new JobMatchAnalysis(

                90,

                95,

                95,

                100,

                90,

                50,

                List.of(
                        "Java",
                        "Spring Boot",
                        "Azure DevOps"
                ),

                List.of(
                        "Kubernetes"
                ),

                List.of(
                        "OpenShift experience "
                                + "is transferable "
                                + "to Kubernetes"
                ),

                List.of(),
                "Strong match for "
                        + "Java backend development.",
                "JAVA_BACKEND",
                true
        );
    }
}