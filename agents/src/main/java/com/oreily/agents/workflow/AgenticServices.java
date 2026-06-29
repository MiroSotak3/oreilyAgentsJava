package com.oreily.agents.workflow;

import com.oreily.agents.common.model.CvReview;

import java.util.concurrent.CompletableFuture;
import java.util.Objects;

public final class AgenticServices {

    private AgenticServices() {
    }

    public static SequenceBuilder sequenceBuilder() {
        return new SequenceBuilder();
    }

    public static ReflectionLoopBuilder loopBuilder() {
        return new ReflectionLoopBuilder();
    }

    public static ParallelBuilder parallelBuilder() {
        return new ParallelBuilder();
    }

    public static final class SequenceBuilder {
        private CvGenerator cvGenerator;
        private CvTailor cvTailor;

        public SequenceBuilder subAgents(CvGenerator cvGenerator, CvTailor cvTailor) {
            this.cvGenerator = Objects.requireNonNull(cvGenerator, "cvGenerator must not be null");
            this.cvTailor = Objects.requireNonNull(cvTailor, "cvTailor must not be null");
            return this;
        }

        public SequenceCvGenerator build() {
            if (cvGenerator == null || cvTailor == null) {
                throw new IllegalStateException("Both cvGenerator and cvTailor must be configured");
            }
            return (lifeStory, instructions) -> {
                String masterCv = cvGenerator.generateCv(lifeStory);
                return cvTailor.tailorCv(masterCv, instructions);
            };
        }
    }

    public static final class ReflectionLoopBuilder {
        private CvReviewer cvReviewer;
        private ScoredCvTailor scoredCvTailor;
        private double exitScore = 0.8;
        private int maxIterations = 3;

        public ReflectionLoopBuilder subAgents(CvReviewer cvReviewer, ScoredCvTailor scoredCvTailor) {
            this.cvReviewer = Objects.requireNonNull(cvReviewer, "cvReviewer must not be null");
            this.scoredCvTailor = Objects.requireNonNull(scoredCvTailor, "scoredCvTailor must not be null");
            return this;
        }

        public ReflectionLoopBuilder exitScore(double exitScore) {
            if (exitScore < 0.0 || exitScore > 1.0) {
                throw new IllegalArgumentException("exitScore must be between 0.0 and 1.0");
            }
            this.exitScore = exitScore;
            return this;
        }

        public ReflectionLoopBuilder maxIterations(int maxIterations) {
            if (maxIterations < 1) {
                throw new IllegalArgumentException("maxIterations must be greater than 0");
            }
            this.maxIterations = maxIterations;
            return this;
        }

        public CvReviewLoop build() {
            if (cvReviewer == null || scoredCvTailor == null) {
                throw new IllegalStateException("Both cvReviewer and scoredCvTailor must be configured");
            }
            return (cv, jobDescription) -> {
                String currentCv = cv;
                for (int i = 0; i < maxIterations; i++) {
                    CvReview review = cvReviewer.reviewCv(currentCv, jobDescription);
                    if (review.score() >= exitScore) {
                        return currentCv;
                    }
                    currentCv = scoredCvTailor.tailorCv(currentCv, review);
                }
                return currentCv;
            };
        }
    }

    public static final class ParallelBuilder {
        private HrCvReviewer hrCvReviewer;
        private ManagerCvReviewer managerCvReviewer;
        private TeamMemberCvReviewer teamMemberCvReviewer;

        public ParallelBuilder subAgents(HrCvReviewer hrCvReviewer,
                                         ManagerCvReviewer managerCvReviewer,
                                         TeamMemberCvReviewer teamMemberCvReviewer) {
            this.hrCvReviewer = Objects.requireNonNull(hrCvReviewer, "hrCvReviewer must not be null");
            this.managerCvReviewer = Objects.requireNonNull(managerCvReviewer, "managerCvReviewer must not be null");
            this.teamMemberCvReviewer = Objects.requireNonNull(teamMemberCvReviewer, "teamMemberCvReviewer must not be null");
            return this;
        }

        public ParallelCvReviewer build() {
            if (hrCvReviewer == null || managerCvReviewer == null || teamMemberCvReviewer == null) {
                throw new IllegalStateException("All reviewers (HR, Manager, TeamMember) must be configured");
            }
            return (candidateCv, jobDescription, hrRequirements, phoneInterviewNotes) -> {
                CompletableFuture<CvReview> hrFuture = CompletableFuture.supplyAsync(
                        () -> hrCvReviewer.reviewCv(candidateCv, phoneInterviewNotes, hrRequirements)
                );
                CompletableFuture<CvReview> managerFuture = CompletableFuture.supplyAsync(
                        () -> managerCvReviewer.reviewCv(candidateCv, jobDescription)
                );
                CompletableFuture<CvReview> teamFuture = CompletableFuture.supplyAsync(
                        () -> teamMemberCvReviewer.reviewCv(candidateCv)
                );

                CvReview hrReview = hrFuture.join();
                CvReview managerReview = managerFuture.join();
                CvReview teamReview = teamFuture.join();

                double averageScore = (hrReview.score() + managerReview.score() + teamReview.score()) / 3.0;
                String mergedFeedback = String.join(System.lineSeparator(),
                        "HR Review: " + hrReview.feedback(),
                        "Manager Review: " + managerReview.feedback(),
                        "TeamMember Review: " + teamReview.feedback());
                return new CvReview(averageScore, mergedFeedback);
            };
        }
    }
}
