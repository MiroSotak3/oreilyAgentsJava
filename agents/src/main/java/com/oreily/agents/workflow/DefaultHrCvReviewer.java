package com.oreily.agents.workflow;

import com.oreily.agents.common.model.CvReview;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.Objects;

@Component
public class DefaultHrCvReviewer implements HrCvReviewer {

    @Override
    public CvReview reviewCv(String candidateCv, String phoneInterviewNotes, String hrRequirements) {
        Objects.requireNonNull(candidateCv, "candidateCv must not be null");
        Objects.requireNonNull(phoneInterviewNotes, "phoneInterviewNotes must not be null");
        Objects.requireNonNull(hrRequirements, "hrRequirements must not be null");

        String cvLower = candidateCv.toLowerCase(Locale.ROOT);
        String hrLower = hrRequirements.toLowerCase(Locale.ROOT);
        String notesLower = phoneInterviewNotes.toLowerCase(Locale.ROOT);

        int matches = 0;
        if (hrLower.contains("communication") && (cvLower.contains("communication") || notesLower.contains("communication"))) {
            matches++;
        }
        if (hrLower.contains("team") && (cvLower.contains("team") || notesLower.contains("team"))) {
            matches++;
        }
        if (hrLower.contains("ownership") && (cvLower.contains("ownership") || notesLower.contains("ownership"))) {
            matches++;
        }
        double score = Math.min(1.0, 0.5 + (matches * 0.12));
        return new CvReview(score, "Strong HR fit in communication and collaboration with good ownership signals.");
    }
}
