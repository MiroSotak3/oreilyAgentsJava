package com.oreily.agents.workflow;

import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class DefaultCvTailor implements CvTailor {

    @Override
    public String tailorCv(String masterCv, String instructions) {
        Objects.requireNonNull(masterCv, "masterCv must not be null");
        Objects.requireNonNull(instructions, "instructions must not be null");

        return masterCv + System.lineSeparator() + System.lineSeparator() +
                "Tailoring Notes" + System.lineSeparator() +
                "- Adapted to the requested job description/instructions." + System.lineSeparator() +
                "- Target context: " + instructions.trim();
    }
}
