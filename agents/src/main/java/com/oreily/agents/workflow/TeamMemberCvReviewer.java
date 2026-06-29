package com.oreily.agents.workflow;

import com.oreily.agents.common.model.CvReview;

public interface TeamMemberCvReviewer {

    CvReview reviewCv(String candidateCv);
}
