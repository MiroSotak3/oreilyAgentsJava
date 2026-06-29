package com.oreily.agents.workflow;

import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
public class DefaultCvGenerator implements CvGenerator {

    @Override
    public String generateCv(String lifeStory) {
        Objects.requireNonNull(lifeStory, "lifeStory must not be null");
        String normalized = lifeStory.trim();
        if (normalized.isEmpty()) {
            return "CV\n\nSummary\n- No candidate information provided.";
        }

        String bullets = Arrays.stream(normalized.split("\\R+"))
                .map(String::trim)
                .filter(line -> !line.isEmpty())
                .map(line -> line.startsWith("-") ? line : "- " + line)
                .collect(Collectors.joining(System.lineSeparator()));

        return "CV" + System.lineSeparator() + System.lineSeparator() +
                "Summary" + System.lineSeparator() +
                bullets;
    }
}
