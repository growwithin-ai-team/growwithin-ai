
package com.growwithin.backend;

import java.util.List;

public record OpportunityMatch(
        String opportunityId,
        String title,
        String readiness,
        List<String> matchingSkills,
        List<String> missingSkills,
        List<String> unverifiedSkills,
        int readinessScore
) {
    public OpportunityMatch(
            String opportunityId,
            String title,
            String readiness,
            List<String> matchingSkills,
            List<String> missingSkills,
            List<String> unverifiedSkills
    ) {
        this(
                opportunityId,
                title,
                readiness,
                matchingSkills,
                missingSkills,
                unverifiedSkills,
                calculateScore(
                        matchingSkills,
                        missingSkills,
                        unverifiedSkills
                )
        );
    }

    private static int calculateScore(
            List<String> matching,
            List<String> missing,
            List<String> unverified
    ) {
        int total = matching.size()
                + missing.size()
                + unverified.size();

        if (total == 0) {
            return 0;
        }

        double earnedPoints =
                matching.size() + unverified.size() * 0.5;

        return (int) Math.round(earnedPoints / total * 100);
    }
}

