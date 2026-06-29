package com.oreily.agents.common.dto;

import com.oreily.agents.common.model.CvReview;

public record CvWorkflowResponse(String masterCv, String tailoredCv, CvReview review) {
}
