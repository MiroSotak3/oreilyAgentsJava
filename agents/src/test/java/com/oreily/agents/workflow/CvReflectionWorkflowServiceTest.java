package com.oreily.agents.workflow;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class CvReflectionWorkflowServiceTest {

    @Test
    void appliesReflectionLoopUntilExitConditionOrMaxIterations() {
        CvReflectionWorkflowService service = new CvReflectionWorkflowService(
                new DefaultCvGenerator(),
                new DefaultCvReviewer(),
                new DefaultScoredCvTailor()
        );

        String result = service.generateReviewedCv(
                "Java backend developer\nBuilt Spring APIs",
                "Backend Java Engineer with Spring Boot and REST API experience"
        );

        assertTrue(result.contains("CV"));
        assertTrue(result.contains("Built Spring APIs"));
        assertTrue(result.contains("Tailoring Iteration"));
    }
}
