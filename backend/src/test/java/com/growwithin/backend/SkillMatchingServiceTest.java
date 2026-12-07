package com.growwithin.backend;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class SkillMatchingServiceTest {
    private final SkillMatchingService service = new SkillMatchingService();

    @Test
    void separatesVerifiedUnverifiedAndMissingSkills() {
        var matches = service.match(List.of(
                new EmployeeSkill("Java", EmployeeSkill.VerificationStatus.VERIFIED),
                new EmployeeSkill("Git", EmployeeSkill.VerificationStatus.UNVERIFIED)
        ));

        var result = matches.stream()
                .filter(match -> match.opportunityId().equals("software-engineer"))
                .findFirst()
                .orElseThrow();

        assertEquals(List.of("Java"), result.matchingSkills());
        assertEquals(List.of("REST APIs"), result.missingSkills());
        assertEquals(List.of("Git"), result.unverifiedSkills());
        assertEquals("GROWTH_OPPORTUNITY", result.readiness());
    }

    @Test
    void calculatesCareerReadinessScore() {
        var matches = service.match(List.of(
                new EmployeeSkill(
                        "Java",
                        EmployeeSkill.VerificationStatus.VERIFIED
                ),
                new EmployeeSkill(
                        "Git",
                        EmployeeSkill.VerificationStatus.UNVERIFIED
                )
        ));

        var softwareEngineer = matches.stream()
                .filter(match -> match.opportunityId()
                        .equals("software-engineer"))
                .findFirst()
                .orElseThrow();

        assertEquals(50, softwareEngineer.readinessScore());
    }

    @Test
    void scoresAllVerifiedSkillsAs100Percent() {
        OpportunityMatch match = new OpportunityMatch(
                "test", "Test", "READY_NOW",
                List.of("Java", "Git", "REST APIs"),
                List.of(),
                List.of()
        );

        assertEquals(100, match.readinessScore());
    }

    @Test
    void scoresAllUnverifiedSkillsAs50Percent() {
        OpportunityMatch match = new OpportunityMatch(
                "test", "Test", "GROWTH_OPPORTUNITY",
                List.of(),
                List.of(),
                List.of("Java", "Git", "REST APIs")
        );

        assertEquals(50, match.readinessScore());
    }

    @Test
    void scoresAllMissingSkillsAsZeroPercent() {
        OpportunityMatch match = new OpportunityMatch(
                "test", "Test", "GROWTH_OPPORTUNITY",
                List.of(),
                List.of("Java", "Git", "REST APIs"),
                List.of()
        );

        assertEquals(0, match.readinessScore());
    }

    @Test
    void scoresEmptySkillListsAsZeroPercent() {
        OpportunityMatch match = new OpportunityMatch(
                "test", "Test", "GROWTH_OPPORTUNITY",
                List.of(),
                List.of(),
                List.of()
        );

        assertEquals(0, match.readinessScore());
    }

}
