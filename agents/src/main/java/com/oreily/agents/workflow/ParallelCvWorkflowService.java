package com.oreily.agents.workflow;

import com.oreily.agents.common.model.CvReview;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class ParallelCvWorkflowService {

    private final ParallelCvReviewer parallelCvReviewer;

    public ParallelCvWorkflowService(HrCvReviewer hrCvReviewer,
                                     ManagerCvReviewer managerCvReviewer,
                                     TeamMemberCvReviewer teamMemberCvReviewer) {
        this.parallelCvReviewer = AgenticServices.parallelBuilder()
                .subAgents(hrCvReviewer, managerCvReviewer, teamMemberCvReviewer)
                .build();
    }

    public CvReview reviewCandidate(String candidateCv,
                                    String jobDescription,
                                    String hrRequirements,
                                    String phoneInterviewNotes) {
        Objects.requireNonNull(candidateCv, "candidateCv must not be null");
        Objects.requireNonNull(jobDescription, "jobDescription must not be null");
        Objects.requireNonNull(hrRequirements, "hrRequirements must not be null");
        Objects.requireNonNull(phoneInterviewNotes, "phoneInterviewNotes must not be null");
        return parallelCvReviewer.reviewCv(candidateCv, jobDescription, hrRequirements, phoneInterviewNotes);
    }
}
