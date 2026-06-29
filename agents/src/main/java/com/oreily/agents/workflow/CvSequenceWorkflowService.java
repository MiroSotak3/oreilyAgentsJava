package com.oreily.agents.workflow;

import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class CvSequenceWorkflowService {

    private final SequenceCvGenerator sequenceCvGenerator;

    public CvSequenceWorkflowService(CvGenerator cvGenerator, CvTailor cvTailor) {
        this.sequenceCvGenerator = AgenticServices.sequenceBuilder()
                .subAgents(cvGenerator, cvTailor)
                .build();
    }

    public String generateTailoredCv(String lifeStory, String jobDescription) {
        Objects.requireNonNull(jobDescription, "jobDescription must not be null");
        String instructions = "Adapt CV to this job description: " + jobDescription;
        return sequenceCvGenerator.generateTailoredCv(lifeStory, instructions);
    }
}
