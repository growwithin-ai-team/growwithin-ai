# GrowWithin AI System Architecture

## 1. Architecture Overview

GrowWithin AI uses a modular client-server architecture that separates the user interface, API processing, business logic, and external AI integration.

The application consists of a React frontend, a Java Spring Boot backend, and an external Google Gemini API integration.

Deterministic skill matching, career readiness scoring, and learning roadmap generation are handled by the backend independently of the external AI service.

This architectural approach supports maintainability, separation of concerns, testability, and continued availability of core functionality when the AI service is unavailable.

## 2. System Architecture Diagram

```mermaid
flowchart TD
    U[Employee] --> F[React Frontend]
    F <-->|HTTP and JSON| C[Spring Boot REST Controller]
    C --> M[Skill Matching Service]
    M --> O[Sample Opportunity Catalog]
    M --> S[Career Readiness Calculation]
    C --> R[Learning Roadmap Service]
    C --> A[AI Career Advice Service]
    A <-->|API Request and Response| G[Google Gemini API]
    A --> B[Fallback Advice]
    M --> P[Career Plan Response]
    S --> P
    R --> P
    A --> P
    B --> P
    P --> C
```

The frontend communicates with the backend through REST API requests. The backend coordinates skill matching, readiness scoring, learning roadmap generation, and AI-generated recommendations before returning structured results to the frontend.

## 3. Technology Architecture

| Layer | Technology | Responsibility |
| --- | --- | --- |
| Presentation | React | User input and results display |
| Frontend tooling | Vite and npm | Local development and production builds |
| API | Spring Boot | REST endpoints and request handling |
| Business logic | Java 21 | Skill matching, scoring, and roadmap generation |
| Data | Sample opportunity catalog | Career opportunities and required skills |
| AI integration | Google Gemini API | Career development recommendations |
| Testing | JUnit and Spring Boot testing tools | Automated backend verification |
| Build management | Maven | Backend dependencies and builds |
| Continuous integration | GitHub Actions | Automated repository checks |
| Version control | Git and GitHub | Collaborative development and change management |

## 4. Component Responsibilities

### React Frontend

The frontend manages:

- Employee skill entry.
- Verification status selection.
- Client-side input validation.
- API request submission.
- Loading and error states.
- Opportunity results.
- Career readiness percentages and progress bars.
- Personalized learning roadmap display.
- AI-generated recommendations and fallback messages.

Business logic and AI credentials are maintained in the backend rather than the frontend.

### MatchController

The REST controller manages communication between the frontend and backend services.

Its responsibilities include:

- Receiving employee skill requests.
- Initiating backend request validation.
- Calling the skill matching service.
- Coordinating AI advice generation.
- Coordinating personalized learning roadmap generation.
- Returning structured API responses.

The controller exposes two endpoints:

- `POST /api/matches`
- `POST /api/matches/with-advice`

### SkillMatchingService

The skill matching service compares employee skills against the requirements of available career opportunities.

It identifies:

- Verified matching skills.
- Missing required skills.
- Unverified required skills.
- Career readiness classifications.

The matching process uses deterministic logic rather than AI-generated assessments.

### OpportunityMatch

The `OpportunityMatch` record represents the results of employee skill analysis for a career opportunity.

It contains the opportunity identifier, title, readiness classification, skill categories, and numerical readiness score.

Career readiness scores are calculated using the following weights:

- Verified skills: 1.0
- Unverified skills: 0.5
- Missing skills: 0.0

The resulting percentage is rounded to the nearest whole number.

### LearningRoadmapService

The learning roadmap service generates personalized 30/60/90-day development plans for each career opportunity.

Missing and unverified skills are processed separately.

Missing skills receive activities focused on foundational learning, hands-on practice, and portfolio projects.

Unverified skills receive activities focused on practical assessments, real-world application, and documented evidence of proficiency.

Each identified skill receives activities throughout all three development periods.

The service operates independently of Google Gemini.

### AiCareerAdviceService

The AI career advice service manages communication with Google Gemini.

Its responsibilities include:

- Preparing AI requests using employee skills and opportunity matching results.
- Submitting requests to the external AI service.
- Processing AI-generated recommendations.
- Managing unsuccessful or delayed requests.
- Returning fallback advice when the AI service is unavailable.

The Gemini API key is retrieved from the backend environment.

### CareerPlanResponse

The `CareerPlanResponse` record combines the results returned by the career development endpoint.

It includes:

- `matches`: Career opportunity matching results.
- `aiAdvice`: AI-generated recommendations or fallback information.
- `learningRoadmaps`: Development plans mapped to career opportunity identifiers.

### RoadmapStep

The `RoadmapStep` record defines an individual development period and its associated activities.

It contains:

- `period`
- `action`

Multiple activities within a development period are combined into a semicolon-separated string.

## 5. Component Relationship Diagram

```mermaid
classDiagram
    class MatchController {
        SkillMatchingService matchingService
        AiCareerAdviceService aiCareerAdviceService
        LearningRoadmapService learningRoadmapService
    }

    class SkillMatchingService {
        match()
    }

    class AiCareerAdviceService {
        generateAdvice()
    }

    class LearningRoadmapService {
        generateRoadmap()
    }

    class OpportunityMatch {
        String opportunityId
        String title
        String readiness
        List matchingSkills
        List missingSkills
        List unverifiedSkills
        int readinessScore
    }

    class CareerPlanResponse {
        List matches
        AiAdvice aiAdvice
        Map learningRoadmaps
    }

    class RoadmapStep {
        String period
        String action
    }

    class AiAdvice {
        String recommendation
        String model
        boolean aiGenerated
    }

    MatchController --> SkillMatchingService
    MatchController --> AiCareerAdviceService
    MatchController --> LearningRoadmapService
    MatchController --> CareerPlanResponse
    SkillMatchingService --> OpportunityMatch
    LearningRoadmapService --> OpportunityMatch
    LearningRoadmapService --> RoadmapStep
    AiCareerAdviceService --> AiAdvice
    CareerPlanResponse --> OpportunityMatch
    CareerPlanResponse --> AiAdvice
    CareerPlanResponse --> RoadmapStep
```

This diagram illustrates the primary backend components and their relationships. It is a simplified representation rather than an exhaustive listing of every class and method.

## 6. Application Data Flow

```mermaid
sequenceDiagram
    actor Employee
    participant Frontend as React Frontend
    participant Controller as MatchController
    participant Matching as SkillMatchingService
    participant Advice as AiCareerAdviceService
    participant Gemini as Google Gemini
    participant Roadmap as LearningRoadmapService

    Employee->>Frontend: Enter skills and verification statuses
    Frontend->>Controller: POST /api/matches/with-advice
    Controller->>Controller: Validate request
    Controller->>Matching: Process employee skills
    Matching-->>Controller: Opportunity matches and readiness scores
    Controller->>Advice: Generate career advice
    Advice->>Gemini: Submit AI request

    alt AI service available
        Gemini-->>Advice: AI-generated recommendation
    else AI service unavailable
        Advice->>Advice: Generate fallback advice
    end

    Advice-->>Controller: Return advice or fallback

    loop Each matched opportunity
        Controller->>Roadmap: Generate development plan
        Roadmap-->>Controller: Return roadmap steps
    end

    Controller-->>Frontend: Return CareerPlanResponse
    Frontend-->>Employee: Display career development results
```

## 7. AI Integration Architecture

Google Gemini is integrated as an external recommendation service rather than the primary decision-making component.

The backend completes deterministic skill analysis before requesting AI-generated advice.

This design provides several advantages:

- Career readiness scores remain consistent for equivalent skill inputs.
- Skill matching does not depend on external AI availability.
- Learning roadmaps remain available when Gemini is unavailable.
- AI-generated recommendations supplement rather than replace deterministic results.
- AI credentials remain within the backend environment.
- AI integration can be maintained separately from the core matching logic.

The current implementation includes timeout and fallback handling to reduce the impact of external service failures.

## 8. Data Architecture

The current prototype uses sample career opportunities and their required skills.

Employee skill information is submitted through REST API requests and processed by the backend.

Primary data structures include:

| Data Structure | Purpose |
| --- | --- |
| EmployeeSkill | Represents an employee skill and verification status. |
| OpportunityMatch | Represents the results of career opportunity analysis. |
| AiAdvice | Contains AI-generated recommendations or fallback information. |
| RoadmapStep | Represents a development period and associated activities. |
| CareerPlanResponse | Combines matching results, advice, and learning roadmaps. |

The current prototype does not persist employee profiles or career development results.

Persistent database integration remains a possible future enhancement.

## 9. Architectural Design Principles

### Separation of Concerns

Frontend presentation, API request handling, matching logic, roadmap generation, and AI integration are maintained as separate components.

### Modularity

Individual services handle specific application responsibilities, allowing functionality to be maintained and tested independently.

### Loose Coupling

Deterministic application functionality does not depend directly on the availability of Google Gemini.

### Maintainability

Dedicated services and structured data models reduce the need to place unrelated business logic within the REST controller.

### Testability

The modular architecture supports automated testing of matching logic, readiness calculations, learning roadmaps, controller behavior, and AI fallback functionality.

### Reliability

Fallback handling allows the application to preserve core career development results when the AI service is unavailable.

## 10. Architectural Decisions and Trade-Offs

| Decision | Rationale | Trade-Off |
| --- | --- | --- |
| Modular Spring Boot backend | Separates business logic and application responsibilities. | Additional components require coordination. |
| React frontend | Provides a responsive and interactive user interface. | Requires separate frontend dependencies and build tooling. |
| Deterministic skill matching | Provides consistent and explainable results. | Matching quality depends on the available skill and opportunity data. |
| Weighted readiness scoring | Recognizes unverified skills without treating them as fully verified. | The selected weights are simplified measures of career readiness. |
| Java-generated learning roadmaps | Provides consistent development guidance without relying on AI availability. | Recommendations are rule-based rather than fully adaptive. |
| External Gemini integration | Provides AI recommendations without training or hosting a custom model. | Introduces external service dependencies and potential latency. |
| Sample opportunity data | Supports development within the project timeline and available resources. | Limits real-world applicability and persistent employee functionality. |

## 11. Security Architecture

The application incorporates the following security and responsible AI practices:

- Backend environment variables for API credentials.
- Employee skill input validation.
- Separation of frontend code from AI credentials.
- AI request timeout and fallback handling.
- Use of fictional employee information during testing.
- Transparent readiness scoring.
- Human review of AI-generated recommendations.

Rate limiting, additional request size restrictions, independent credential verification, and production security controls remain areas for future development.

## 12. Local Deployment Architecture

```mermaid
flowchart LR
    B[Employee Web Browser]
    F["Vite Frontend - localhost:5173"]
    S["Spring Boot Backend - localhost:8080"]
    G[Google Gemini API]

    B <-->|HTTP| F
    F <-->|Development Proxy - /api| S
    S <-->|HTTPS| G
```

The frontend and backend run as separate local processes.

The Vite development proxy forwards API requests to the Spring Boot backend.

Production hosting, HTTPS configuration for the application itself, and production API routing require additional deployment configuration.

## 13. Architecture Evolution

The system architecture evolved through iterative development and peer review.

Major refinements included:

- Improved employee skill input validation.
- AI timeout and fallback handling.
- Career readiness scoring.
- Dedicated learning roadmap generation.
- Inclusion of all identified skill gaps.
- Separate development and verification activities.
- Progressive skill development throughout all three roadmap periods.
- Expanded automated testing.

These changes strengthened the separation of responsibilities and improved the reliability and completeness of career development recommendations.

## Related Documentation

- [Main Project README](../README.md)
- [API Documentation](API.md)
- [Installation Guide](INSTALLATION.md)
- [User Manual](USER_MANUAL.md)
- [Frontend Documentation](../frontend/README.md)
