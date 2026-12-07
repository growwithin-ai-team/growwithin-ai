
package com.growwithin.backend;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class LearningRoadmapServiceTest {

    private final LearningRoadmapService service =
            new LearningRoadmapService();

    @Test
    void generatesPersonalizedRoadmap() {
        OpportunityMatch match = new OpportunityMatch(
                "software-engineer",
                "Software Engineer",
                "GROWTH_OPPORTUNITY",
                List.of("Java"),
                List.of("REST APIs"),
                List.of("Git")
        );

        List<RoadmapStep> roadmap =
                service.generateRoadmap(match);

        assertEquals(3, roadmap.size());
        assertEquals("Days 1-30", roadmap.get(0).period());
        assertTrue(roadmap.get(0).action().contains("REST APIs"));
        assertTrue(roadmap.stream()
                .anyMatch(step -> step.action().contains("Git")
                        && step.action().contains("Validate")));
    }

    @Test
    void generatesRoadmapForReadyEmployee() {
        OpportunityMatch match = new OpportunityMatch(
                "software-engineer",
                "Software Engineer",
                "READY_NOW",
                List.of("Java", "Git", "REST APIs"),
                List.of(),
                List.of()
        );

        List<RoadmapStep> roadmap =
                service.generateRoadmap(match);

        assertEquals(3, roadmap.size());
        assertTrue(roadmap.get(0).action()
                .contains("Maintain"));
    }

    @Test
    void includesAllMissingAndUnverifiedSkills() {
        List<String> missing = List.of(
                "REST APIs", "SQL", "Docker", "AWS", "React"
        );
        List<String> unverified = List.of("Git", "Agile");

        OpportunityMatch match = new OpportunityMatch(
                "software-engineer",
                "Software Engineer",
                "GROWTH_OPPORTUNITY",
                List.of("Java"),
                missing,
                unverified
        );

        List<RoadmapStep> roadmap =
                service.generateRoadmap(match);

        assertEquals(3, roadmap.size());

        String allActions = roadmap.stream()
                .map(RoadmapStep::action)
                .collect(java.util.stream.Collectors.joining(" "));

        for (String skill : missing) {
            assertTrue(allActions.contains(skill),
                    "Missing skill not included: " + skill);
        }

        for (String skill : unverified) {
            assertTrue(allActions.contains("Validate your " + skill),
                    "Unverified skill not included: " + skill);
        }
    }


    @Test
    void providesActionableStepsForSingleMissingSkill() {
        OpportunityMatch match = new OpportunityMatch(
                "software-engineer",
                "Software Engineer",
                "GROWTH_OPPORTUNITY",
                List.of("Java"),
                List.of("REST APIs"),
                List.of()
        );

        List<RoadmapStep> roadmap = service.generateRoadmap(match);

        assertEquals(3, roadmap.size());
        assertTrue(roadmap.get(0).action().contains("Learn the fundamentals of REST APIs"));
        assertTrue(roadmap.get(1).action().contains("hands-on exercises using REST APIs"));
        assertTrue(roadmap.get(2).action().contains("portfolio project"));
    }

}

