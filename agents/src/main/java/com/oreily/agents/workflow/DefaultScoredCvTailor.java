package com.oreily.agents.workflow;

import com.oreily.agents.common.model.CvReview;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class DefaultScoredCvTailor implements ScoredCvTailor {

    private static final Pattern ITERATION_PATTERN = Pattern.compile("Tailoring Iteration", Pattern.CASE_INSENSITIVE);

    @Override
    public String tailorCv(String cv, CvReview cvReview) {
        Objects.requireNonNull(cv, "cv must not be null");
        Objects.requireNonNull(cvReview, "cvReview must not be null");

        int nextIteration = countIterations(cv) + 1;
        return cv + System.lineSeparator() + System.lineSeparator() +
                "Tailoring Iteration " + nextIteration + System.lineSeparator() +
                "- Reviewer feedback: " + cvReview.feedback() + System.lineSeparator() +
                "- Emphasized relevant backend achievements and role-specific strengths.";
    }

    private int countIterations(String cv) {
        Matcher matcher = ITERATION_PATTERN.matcher(cv);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }
}
