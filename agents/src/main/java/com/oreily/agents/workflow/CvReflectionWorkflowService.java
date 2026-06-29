package com.oreily.agents.workflow;

import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class CvReflectionWorkflowService {

    private final LoopCvReviewer loopCvReviewer;

    public CvReflectionWorkflowService(CvGenerator cvGenerator, CvReviewer cvReviewer, ScoredCvTailor scoredCvTailor) {
        CvReviewLoop cvReviewLoop = AgenticServices.loopBuilder()
                .subAgents(cvReviewer, scoredCvTailor)
                .exitScore(0.8)
                .maxIterations(3)
                .build();

        this.loopCvReviewer = (lifeStory, jobDescription) -> {
            String masterCv = cvGenerator.generateCv(lifeStory);
            return cvReviewLoop.refineCv(masterCv, jobDescription);
        };
    }

    public String generateReviewedCv(String lifeStory, String jobDescription) {
        Objects.requireNonNull(lifeStory, "lifeStory must not be null");
        Objects.requireNonNull(jobDescription, "jobDescription must not be null");
        return loopCvReviewer.reviewCv(lifeStory, jobDescription);
    }
}
