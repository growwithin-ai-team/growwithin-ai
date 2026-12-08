# GrowWithin AI

GrowWithin AI is a workforce development application that matches employee skills with internal career opportunities. It identifies verified, unverified, and missing skills, calculates career readiness scores, generates personalized 30/60/90-day learning roadmaps, and uses Google Gemini to provide career development recommendations.

## Application Features

- Spring Boot REST API
- Employee skill validation
- Skill-to-opportunity matching
- Readiness and skill-gap analysis
- Percentage-based career readiness scoring
- Personalized 30/60/90-day learning roadmaps
- Development activities for all identified missing skills
- Proficiency validation activities for unverified skills
- Google Gemini AI career recommendations
- Fallback functionality when the AI service is unavailable
- Automated unit and controller tests
- GitHub Actions continuous integration
- React interface for entering employee skills and viewing results
- Responsive layout with loading, validation, and error messages

## Technology Stack

| Technology | Purpose |
| --- | --- |
| Java 21 | Backend development |
| Spring Boot 4 | REST API and application services |
| Maven | Backend dependency management, builds, and testing |
| Google Gemini API | AI-generated career recommendations |
| React | User interface |
| Vite | Frontend development and builds |
| Node.js 24 LTS and npm | Frontend runtime tooling and dependency management |
| ESLint | Frontend code quality |
| GitHub Actions | Continuous integration |
| Git and GitHub | Version control and collaboration |

## Project Structure

- `backend` - Spring Boot API, matching logic, career readiness scoring, learning roadmap generation, AI integration, and automated tests
- `frontend` - React interface, styling, and Vite configuration
- `.github/workflows` - Automated continuous integration configuration
- `docs` - Technical and project documentation

## API Endpoints

### Skill Matching

`POST /api/matches`

Returns matching career opportunities, readiness classifications, career readiness scores, and matching, missing, and unverified skills without requesting AI-generated advice.

### Skill Matching with AI Advice

`POST /api/matches/with-advice`

Returns opportunity matches, career readiness scores, personalized 30/60/90-day learning roadmaps, and a Gemini-generated career recommendation when available.

If the AI service is unavailable, fallback information is returned while preserving the skill matches, readiness scores, and learning roadmaps.

Example request:

```json
{
  "employeeSkills": [
    {
      "name": "Java",
      "verificationStatus": "VERIFIED"
    },
    {
      "name": "Git",
      "verificationStatus": "VERIFIED"
    },
    {
      "name": "REST APIs",
      "verificationStatus": "UNVERIFIED"
    }
  ]
}
```

## Career Readiness Scoring

Career readiness scores are calculated using deterministic Java logic based on the employee's skills relative to the requirements of each career opportunity.

| Skill Classification | Credit |
| --- | --- |
| Verified | 100% |
| Unverified | 50% |
| Missing | 0% |

The total points earned are divided by the number of required skills, converted into a percentage, and rounded to the nearest whole number.

For example, an employee with one verified skill, one unverified skill, and one missing skill for an opportunity requiring three skills receives a career readiness score of 50%.

Opportunities with no required skills currently return a score of 0%.

The score provides career development guidance and is not intended to independently determine eligibility for employment or promotion.

## Personalized Learning Roadmaps

The Java backend generates personalized 30/60/90-day learning roadmaps based on all missing and unverified skills associated with each career opportunity.

Missing and unverified skills are handled separately to recognize the difference between acquiring new knowledge and demonstrating existing proficiency.

| Development Period | Missing Skills | Unverified Skills |
| --- | --- | --- |
| Days 1-30 | Learn fundamental concepts | Validate proficiency through practical assessments |
| Days 31-60 | Complete hands-on exercises | Apply existing skills in real-world tasks |
| Days 61-90 | Demonstrate skills in documented portfolio projects | Document evidence of proficiency in a portfolio |

Each development period includes activities for all identified missing and unverified skills.

Employees who meet all skill requirements receive recommendations focused on maintaining existing skills, building a portfolio project, and preparing for advanced career opportunities.

Learning roadmaps are generated independently of Google Gemini, allowing structured development guidance to remain available when the external AI service is unavailable.

## AI Integration

GrowWithin AI uses the Google Gemini API to generate career development recommendations based on employee skills and opportunity matching results.

AI-generated recommendations are separated from deterministic skill matching, readiness scoring, and learning roadmap generation. This separation allows the core application to remain functional when Gemini is unavailable.

The criteria for evaluating AI recommendation quality include:

- Relevance to employee skills
- Alignment with available career opportunities
- Accuracy in addressing identified skill gaps
- Appropriate treatment of verified and unverified skills
- Consistency with the application's intended purpose
- Reliability across different employee skill profiles

AI-generated recommendations are advisory and require human review before being used in career decisions.

## Local Setup

### Prerequisites

- JDK 21
- Node.js 24 LTS
- npm
- Git
- Google Gemini API key for live AI recommendations

The commands below use Bash or Git Bash.

### Clone the Repository

```bash
git clone https://github.com/growwithin-ai-team/growwithin-ai.git
cd growwithin-ai
```

Access to the repository is required.

### Configure and Run the Backend

The Gemini API key must be stored in an environment variable. Do not commit API keys to the repository.

From the repository root:

```bash
export GEMINI_API_KEY='your-api-key'
cd backend
sh mvnw spring-boot:run
```

Replace `your-api-key` with your actual Gemini API key locally.

Without `GEMINI_API_KEY`, deterministic skill matching, readiness scoring, and learning roadmap generation remain available, with fallback information provided in place of live AI advice.

The backend runs at http://localhost:8080.

### Test the API

The AI endpoint can be tested from a separate terminal:

```bash
curl -X POST http://localhost:8080/api/matches/with-advice \
  -H "Content-Type: application/json" \
  -d '{
    "employeeSkills": [
      {"name": "Java", "verificationStatus": "VERIFIED"},
      {"name": "Git", "verificationStatus": "VERIFIED"},
      {"name": "REST APIs", "verificationStatus": "UNVERIFIED"}
    ]
  }'
```

## Run the Frontend

Start the backend using the instructions above.

In a separate terminal, from the repository root:

```bash
cd frontend
npm ci
npm run dev
```

Open the URL printed by Vite, normally http://localhost:5173.

The development proxy forwards `/api` requests to the backend at http://localhost:8080. Both servers must remain running while using the application locally.

## Application Usage

1. Open the GrowWithin AI interface.
2. Enter sample employee skills.
3. Select Verified or Unverified for each skill.
4. Select Find opportunities.
5. Review the available career opportunities.
6. Review career readiness percentages and classifications.
7. Review matching, missing, and unverified skills.
8. Review the personalized 30/60/90-day learning roadmap.
9. Review AI-generated career advice when available.

When Gemini is unavailable, the interface displays fallback information while retaining deterministic career development results.

Use fictional employee information for demonstrations and testing.

## Testing

The application includes automated backend tests covering:

- Employee skill validation
- Skill-to-opportunity matching
- Verified, unverified, and missing skill classification
- Career readiness scoring
- Readiness scoring edge cases
- Personalized learning roadmap generation
- Inclusion of multiple missing and unverified skills
- Roadmap generation for employees who meet all skill requirements
- Roadmap generation for employees with a single missing skill
- API controller behavior
- AI service fallback behavior
- Availability of readiness scores and learning roadmaps during AI fallback

### Backend Testing

Run all backend tests from the repository root:

```bash
sh backend/mvnw -f backend/pom.xml test
```

The latest roadmap enhancement pull request reported 14 passing backend tests.

### Frontend Testing

Run the frontend checks from the repository root:

```bash
cd frontend
npm ci
npm run build
npm run lint
```

The production build is written to the `dist` directory.

### Functional Testing

Functional testing includes:

- Employee skill entry and submission
- Input validation and error handling
- Opportunity matching accuracy
- Career readiness calculations
- Learning roadmap generation
- AI-generated career recommendations
- Fallback behavior when Gemini is unavailable
- Responsive interface behavior

Test coverage reports, performance benchmarks, and supporting evidence are documented separately as part of the final project portfolio.

## Continuous Integration and Deployment

GrowWithin AI uses GitHub Actions to support automated testing and collaborative development.

The development workflow includes:

1. Creating feature branches.
2. Implementing and testing changes.
3. Submitting pull requests.
4. Conducting peer code reviews.
5. Reviewing automated test results.
6. Addressing identified issues.
7. Integrating approved changes into the main branch.

Workflow configuration files are located in the [.github/workflows](.github/workflows) directory.

Workflow execution results and collaboration evidence are available through:

- [GitHub Actions](https://github.com/growwithin-ai-team/growwithin-ai/actions)
- [Pull Requests and Peer Reviews](https://github.com/growwithin-ai-team/growwithin-ai/pulls?q=is%3Apr)
- [Commit History](https://github.com/growwithin-ai-team/growwithin-ai/commits/main/)
- [Repository Issues](https://github.com/growwithin-ai-team/growwithin-ai/issues)

Continuous integration is implemented. Production deployment and hosting remain separate considerations for the prototype.

## Security and Ethics

### API Key Protection

Gemini API keys are retrieved from backend environment variables and must never be stored in source control or frontend code.

### Input Validation and Reliability

The application includes employee skill input validation and fallback functionality.

The AI integration includes timeout and fallback handling to reduce the impact of unsuccessful or delayed AI requests.

### Data Privacy

Only fictional employee data should be used for demonstrations and testing. The application does not require actual employee records or confidential company information.

### Fairness and Transparency

GrowWithin AI distinguishes between verified, unverified, and missing skills to promote transparency in career readiness assessments.

Unverified skills receive partial credit and proficiency validation recommendations instead of being treated as missing skills.

Verification statuses are manually selected within the current application and do not represent independently validated credentials.

The readiness scoring methodology is documented so users can understand how percentages are calculated.

### Responsible AI Use

AI-generated recommendations and career readiness scores are intended to support professional development.

They are not intended to replace human judgment or independently determine employment, promotion, or compensation decisions.

## Peer Review and Continuous Improvement

GrowWithin AI was developed through an iterative process involving feature branches, pull requests, automated testing, and peer code reviews.

Peer review identified four improvement areas in the initial career readiness and learning roadmap implementation.

| Review Finding | Resolution |
| --- | --- |
| Learning roadmaps omitted skill gaps when more than three skills required development | Roadmaps now include all identified skill gaps. |
| Missing and unverified skills received similar development activities | Separate learning and proficiency validation activities were implemented. |
| Career readiness scoring required additional edge-case testing | Tests were added for verified, unverified, missing, and empty skill classifications. |
| Additional fallback integration testing was needed | Controller testing was expanded to verify readiness scores and roadmaps remain available when Gemini is unavailable. |

Subsequent improvements introduced progressive activities for each missing and unverified skill throughout all three development periods.

These changes demonstrate how peer feedback contributed to functional improvements, expanded testing, and better alignment with project requirements.

Related pull requests:

- [PR #8: Career Readiness Scoring and Personalized Learning Roadmaps](https://github.com/growwithin-ai-team/growwithin-ai/pull/8)
- [PR #9: Follow-up Career Development Improvements](https://github.com/growwithin-ai-team/growwithin-ai/pull/9)

## Team and Individual Contributions

### Anastasiia Korpusova

**Integration Lead and Co-Lead Architect**

- Google Gemini API integration
- AI recommendation generation and fallback functionality
- Career readiness scoring
- Personalized learning roadmap implementation
- Backend testing and integration
- Peer code reviews
- Implementation of corrective changes based on peer feedback
- Technical documentation

### Janae Henry

**Interface Designer and Co-Lead Architect**

- Skill-to-opportunity matching logic
- Employee skill validation
- REST API development and interface specifications
- Frontend development and integration
- Unit and controller testing
- Security and ethical risk assessments
- Peer code reviews and technical debt identification
- Final project documentation

### Shared Responsibilities

- System architecture and design decisions
- Repository management
- Iterative development and integration
- Quality assurance
- Technical debt mitigation
- Final application documentation and delivery

## Application Status

GrowWithin AI includes a responsive React interface connected to a Spring Boot backend providing employee skill matching, career readiness scoring, personalized learning roadmaps, and Gemini-generated career advice.

Previous frontend testing confirmed that skill matches remain visible when AI advice is unavailable. Live Gemini advice was also successfully verified through the React frontend using sample employee skills.

The latest career development enhancements address all identified missing and unverified skills and provide structured, actionable guidance throughout each development period.

The application demonstrates an integrated approach to workforce development through deterministic skill analysis and AI-assisted career recommendations.

## Known Limitations and Technical Debt

### Current Limitations

- Career opportunities are based on sample data.
- Employee skill verification statuses are manually selected.
- Employee profiles and results are not saved.
- Live AI advice depends on Gemini configuration and service availability.
- Production hosting and API routing require additional configuration.

### Future Improvements

- Implement persistent employee profiles.
- Integrate independently validated employee credentials.
- Expand the career opportunity and training resource catalogs.
- Expand automated frontend test coverage.
- Implement rate limiting and appropriate request size restrictions to further protect the AI endpoint.
- Implement production hosting and automated deployment.
- Conduct additional scalability and performance testing.

### Dependency Security

Previous frontend dependency audits identified five high-severity vulnerabilities involving Vite and picomatch. These findings were recorded as technical debt.

An updated dependency audit is required to determine their current status and appropriate remediation.

From the frontend directory:

```bash
npm audit
```

## Documentation

### Application and User Documentation

- [Installation Guide](docs/INSTALLATION.md)
- [User Manual](docs/USER_MANUAL.md)
- [Frontend Documentation](frontend/README.md)

### Technical Documentation

- [API Documentation](docs/API.md)
- [System Architecture](docs/ARCHITECTURE.md)
- [CI/CD Documentation](docs/CI_CD.md)
- [Testing and Code Coverage](docs/TESTING.md)
- [Performance Benchmarks](docs/PERFORMANCE.md)
- [Security and Ethics](docs/SECURITY_AND_ETHICS.md)
- [Technical Debt and Continuous Improvement](docs/TECHNICAL_DEBT.md)

### Team Collaboration and Contributions

- [Individual Team Contributions](docs/CONTRIBUTIONS.md)
- [GitHub Actions](https://github.com/growwithin-ai-team/growwithin-ai/actions)
- [Pull Requests and Code Reviews](https://github.com/growwithin-ai-team/growwithin-ai/pulls?q=is%3Apr)
- [Commit History](https://github.com/growwithin-ai-team/growwithin-ai/commits/main/)
- [Repository Contributors](https://github.com/growwithin-ai-team/growwithin-ai/graphs/contributors)


## Academic Project

GrowWithin AI was developed as a collaborative capstone project for CMSC 495 at the University of Maryland Global Campus.

The project demonstrates modular software architecture, iterative development, AI integration, collaborative version control, automated testing, responsible AI practices, and professional software documentation.
