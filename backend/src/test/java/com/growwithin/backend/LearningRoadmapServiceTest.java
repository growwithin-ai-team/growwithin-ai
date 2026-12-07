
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
        assertTrue(roadmap.get(1).action().contains("Git"));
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
}

