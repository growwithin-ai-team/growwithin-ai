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

        for (String skill : missing) {
            actions.get(0).add(
                    "Learn the fundamentals of " + skill);
            actions.get(1).add(
                    "Complete hands-on exercises using " + skill);
            actions.get(2).add(
                    "Demonstrate " + skill
                    + " in a documented portfolio project");
        }

        for (String skill : unverified) {
            actions.get(0).add(
                    "Validate your " + skill
                    + " skills through a practical assessment");
            actions.get(1).add(
                    "Apply " + skill + " in a real-world task");
            actions.get(2).add(
                    "Document evidence of your " + skill
                    + " skills in your portfolio");
        }

        String[] fallbackActions = {
                "Review the requirements for your target role",
                "Build a practical project demonstrating your skills",
                "Document your achievements and prepare for interviews"
        };

        List<RoadmapStep> roadmap = new ArrayList<>();

        for (int i = 0; i < periods.length; i++) {
            String action = actions.get(i).isEmpty()
                    ? fallbackActions[i]
                    : String.join("; ", actions.get(i));

            roadmap.add(new RoadmapStep(periods[i], action));
        }

        return roadmap;
    }
}
