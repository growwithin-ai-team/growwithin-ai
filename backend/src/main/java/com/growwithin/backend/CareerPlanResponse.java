package com.growwithin.backend;

import java.util.List;
import java.util.Map;

public record CareerPlanResponse(
        List<OpportunityMatch> matches,
        AiAdvice aiAdvice,
        Map<String, List<RoadmapStep>> learningRoadmaps
) {}

