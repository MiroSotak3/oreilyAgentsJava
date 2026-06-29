package com.oreily.agents.workflow;

import com.oreily.agents.common.model.CvReview;

public interface HrCvReviewer {

    CvReview reviewCv(String candidateCv, String phoneInterviewNotes, String hrRequirements);
}
