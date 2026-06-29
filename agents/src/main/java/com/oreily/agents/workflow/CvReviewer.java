package com.oreily.agents.workflow;

import com.oreily.agents.common.model.CvReview;

public interface CvReviewer {

    CvReview reviewCv(String cv, String jobDescription);
}
