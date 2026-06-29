package com.oreily.agents.workflow;

import com.oreily.agents.common.model.CvReview;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class DefaultCvReviewer implements CvReviewer {

    private static final Pattern ITERATION_PATTERN = Pattern.compile("Tailoring Iteration", Pattern.CASE_INSENSITIVE);

    @Override
    public CvReview reviewCv(String cv, String jobDescription) {
        Objects.requireNonNull(cv, "cv must not be null");
        Objects.requireNonNull(jobDescription, "jobDescription must not be null");

        int iterationCount = countIterations(cv);
        double score = Math.min(1.0, 0.45 + (iterationCount * 0.2) + keywordAlignmentScore(cv, jobDescription));
        String feedback = "Improve alignment with role requirements and include concrete outcomes from relevant experience.";
        return new CvReview(score, feedback);
    }

    private int countIterations(String cv) {
        Matcher matcher = ITERATION_PATTERN.matcher(cv);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }

    private double keywordAlignmentScore(String cv, String jobDescription) {
        String cvLower = cv.toLowerCase();
        String jobLower = jobDescription.toLowerCase();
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
        return matches * 0.05;
    }
}
