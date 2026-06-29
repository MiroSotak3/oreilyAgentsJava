package com.oreily.agents.workflow;

import com.oreily.agents.common.model.CvReview;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.Objects;

@Component
public class DefaultManagerCvReviewer implements ManagerCvReviewer {

    @Override
    public CvReview reviewCv(String candidateCv, String jobDescription) {
        Objects.requireNonNull(candidateCv, "candidateCv must not be null");
        Objects.requireNonNull(jobDescription, "jobDescription must not be null");

        String cvLower = candidateCv.toLowerCase(Locale.ROOT);
        String jobLower = jobDescription.toLowerCase(Locale.ROOT);

        int matches = 0;
        if (jobLower.contains("java") && cvLower.contains("java")) {
            matches++;
        }
        if (jobLower.contains("spring") && cvLower.contains("spring")) {
            matches++;
        }
        if (jobLower.contains("api") && cvLower.contains("api")) {
            matches++;
        }
        if (jobLower.contains("sql") && cvLower.contains("sql")) {
            matches++;
        }
        double score = Math.min(1.0, 0.45 + (matches * 0.13));
        return new CvReview(score, "Technical profile aligns with backend role requirements and delivery scope.");
    }
}
