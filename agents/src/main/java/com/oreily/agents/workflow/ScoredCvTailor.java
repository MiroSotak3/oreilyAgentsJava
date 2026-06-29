package com.oreily.agents.workflow;

import com.oreily.agents.common.model.CvReview;

public interface ScoredCvTailor {

    String tailorCv(String cv, CvReview cvReview);
}
