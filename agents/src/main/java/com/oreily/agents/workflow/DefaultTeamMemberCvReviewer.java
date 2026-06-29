package com.oreily.agents.workflow;

import com.oreily.agents.common.model.CvReview;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.Objects;

@Component
public class DefaultTeamMemberCvReviewer implements TeamMemberCvReviewer {

    @Override
    public CvReview reviewCv(String candidateCv) {
        Objects.requireNonNull(candidateCv, "candidateCv must not be null");

        String cvLower = candidateCv.toLowerCase(Locale.ROOT);
        int matches = 0;
        if (cvLower.contains("team")) {
            matches++;
        }
        if (cvLower.contains("collaboration") || cvLower.contains("collaborate")) {
            matches++;
        }
        if (cvLower.contains("mentor") || cvLower.contains("mentoring")) {
            matches++;
        }
        double score = Math.min(1.0, 0.5 + (matches * 0.12));
        return new CvReview(score, "Candidate appears collaborative and likely to integrate well with the team.");
    }
}
