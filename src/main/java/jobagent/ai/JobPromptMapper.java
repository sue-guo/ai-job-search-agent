package jobagent.ai;

import jobagent.job.Job;
import org.springframework.stereotype.Component;

@Component
public class JobPromptMapper {

    public String toPrompt(Job job) {

        return """
                JOB POSTING

                Title:
                %s

                Company:
                %s

                Location:
                %s

                Work Mode:
                %s

                Description:
                %s
                """.formatted(
                job.getTitle(),
                job.getCompany(),
                job.getLocation(),
                job.getWorkMode(),
                job.getDescription()
        );
    }
}