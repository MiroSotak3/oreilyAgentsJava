package com.oreily.agents.workflow;

import com.oreily.agents.common.model.CvReview;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ParallelCvWorkflowServiceTest {

    @Test
    void aggregatesParallelReviewsWithAverageScoreAndMergedFeedback() {
        HrCvReviewer hrReviewer = (cv, notes, req) -> new CvReview(0.6, "HR feedback");
        ManagerCvReviewer managerReviewer = (cv, jd) -> new CvReview(0.9, "Manager feedback");
        TeamMemberCvReviewer teamReviewer = cv -> new CvReview(0.75, "Team feedback");

        ParallelCvWorkflowService service = new ParallelCvWorkflowService(hrReviewer, managerReviewer, teamReviewer);
        CvReview review = service.reviewCandidate("cv", "job", "hr", "notes");

        assertEquals(0.75, review.score(), 0.0001);
        assertTrue(review.feedback().contains("HR Review: HR feedback"));
        assertTrue(review.feedback().contains("Manager Review: Manager feedback"));
        assertTrue(review.feedback().contains("TeamMember Review: Team feedback"));
    }
}
