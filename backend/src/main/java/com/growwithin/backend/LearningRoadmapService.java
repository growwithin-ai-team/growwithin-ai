package com.growwithin.backend;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class LearningRoadmapService {

    public List<RoadmapStep> generateRoadmap(
            OpportunityMatch match) {

        List<String> missing = match.missingSkills();
        List<String> unverified = match.unverifiedSkills();

        if (missing.isEmpty() && unverified.isEmpty()) {
            return List.of(
                    new RoadmapStep(
                            "Days 1-30",
                            "Maintain and strengthen existing skills"),
                    new RoadmapStep(
                            "Days 31-60",
                            "Build a portfolio project"),
                    new RoadmapStep(
                            "Days 61-90",
                            "Prepare for advanced career opportunities")
            );
        }

        String[] periods = {
                "Days 1-30",
                "Days 31-60",
                "Days 61-90"
        };

        List<List<String>> actions = new ArrayList<>();

        for (int i = 0; i < periods.length; i++) {
            actions.add(new ArrayList<>());
        }

        for (int i = 0; i < missing.size(); i++) {
            String skill = missing.get(i);
            int period = i % periods.length;

            String action = switch (period) {
                case 0 -> "Learn the fundamentals of " + skill;
                case 1 -> "Practice " + skill
                        + " through hands-on exercises";
                default -> "Build a project demonstrating " + skill;
            };

            actions.get(period).add(action);
        }

        for (int i = 0; i < unverified.size(); i++) {
            String skill = unverified.get(i);
            int period = i % periods.length;

            actions.get(period).add(
                    "Validate your " + skill
                    + " skills through a practical assessment "
                    + "or portfolio evidence"
            );
        }

        List<RoadmapStep> roadmap = new ArrayList<>();

        for (int i = 0; i < periods.length; i++) {
            String action = actions.get(i).isEmpty()
                    ? "Continue developing your career skills"
                    : String.join("; ", actions.get(i));

            roadmap.add(new RoadmapStep(periods[i], action));
        }

        return roadmap;
    }
}
