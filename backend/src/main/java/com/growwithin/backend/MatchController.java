
package com.growwithin.backend;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/matches")
public class MatchController {

    private final SkillMatchingService matchingService;
    private final AiCareerAdviceService aiCareerAdviceService;
    private final LearningRoadmapService learningRoadmapService;

    public MatchController(
            SkillMatchingService matchingService,
            AiCareerAdviceService aiCareerAdviceService,
            LearningRoadmapService learningRoadmapService) {

        this.matchingService = matchingService;
        this.aiCareerAdviceService = aiCareerAdviceService;
        this.learningRoadmapService = learningRoadmapService;
    }

    @PostMapping
    public List<OpportunityMatch> match(
            @Valid @RequestBody MatchRequest request) {

        return matchingService.match(request.employeeSkills());
    }

    @PostMapping("/with-advice")
    public CareerPlanResponse matchWithAdvice(
            @Valid @RequestBody MatchRequest request) {

        List<OpportunityMatch> matches =
                matchingService.match(request.employeeSkills());

        AiAdvice aiAdvice =
                aiCareerAdviceService.generateAdvice(
                        request.employeeSkills(), matches);

        Map<String, List<RoadmapStep>> roadmaps =
                matches.stream().collect(Collectors.toMap(
                        OpportunityMatch::opportunityId,
                        learningRoadmapService::generateRoadmap
                ));

        return new CareerPlanResponse(
                matches,
                aiAdvice,
                roadmaps
        );
    }
}

