package com.oreily.agents.workflow;

import com.oreily.agents.common.model.CvReview;

public interface ParallelCvReviewer {

    CvReview reviewCv(String candidateCv, String jobDescription, String hrRequirements, String phoneInterviewNotes);
}
