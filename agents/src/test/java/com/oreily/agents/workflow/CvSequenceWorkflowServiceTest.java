package com.oreily.agents.workflow;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class CvSequenceWorkflowServiceTest {

    @Test
    void generatesTailoredCvFromLifeStoryAndJobDescription() {
        CvSequenceWorkflowService service =
                new CvSequenceWorkflowService(new DefaultCvGenerator(), new DefaultCvTailor());

        String result = service.generateTailoredCv(
                "Java backend developer\nBuilt REST APIs",
                "Backend Java Engineer with Spring Boot");

        assertTrue(result.contains("CV"));
        assertTrue(result.contains("Built REST APIs"));
        assertTrue(result.contains("Tailoring Notes"));
        assertTrue(result.contains("Backend Java Engineer with Spring Boot"));
    }
}
