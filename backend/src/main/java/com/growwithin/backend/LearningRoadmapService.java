
package com.growwithin.backend;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class LearningRoadmapService {

    public List<RoadmapStep> generateRoadmap(
            OpportunityMatch match) {

        List<String> skillsToDevelop = new ArrayList<>();
        skillsToDevelop.addAll(match.missingSkills());
        skillsToDevelop.addAll(match.unverifiedSkills());

        if (skillsToDevelop.isEmpty()) {
            return List.of(
                    new RoadmapStep(
                            "Days 1-30",
                            "Maintain and strengthen existing skills"
                    ),
                    new RoadmapStep(
                            "Days 31-60",
                            "Build a portfolio project"
                    ),
                    new RoadmapStep(
                            "Days 61-90",
                            "Prepare for advanced career opportunities"
                    )
            );
        }

        List<RoadmapStep> roadmap = new ArrayList<>();

        String[] periods = {
                "Days 1-30",
                "Days 31-60",
                "Days 61-90"
        };

        for (int i = 0; i < periods.length; i++) {
            String skill = skillsToDevelop.get(
                    i % skillsToDevelop.size()
            );

            String action = switch (i) {
                case 0 -> "Learn the fundamentals of " + skill;
                case 1 -> "Practice " + skill
                        + " through hands-on exercises";
                default -> "Build a project demonstrating " + skill;
            };

            roadmap.add(new RoadmapStep(periods[i], action));
        }

        return roadmap;
    }
}

