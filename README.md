# GrowWithin AI

GrowWithin AI is a workforce development application that matches employee skills with internal career opportunities. It identifies verified, unverified, and missing skills, calculates career readiness scores, generates personalized 30/60/90-day learning roadmaps, and uses Google Gemini to provide career development recommendations.

## Application Features

- Spring Boot REST API
- Employee skill validation
- Skill-to-opportunity matching
- Readiness and skill-gap analysis
- Percentage-based career readiness scoring
- Personalized 30/60/90-day learning roadmaps
- Google Gemini AI career recommendations
- Fallback functionality when the AI service is unavailable
- Automated unit and controller tests
- GitHub Actions continuous integration
- React interface for entering employee skills and viewing results
- Responsive layout with loading, validation, and error messages

## Technology Stack

- Java 21
- Spring Boot 4
- Maven
- Google Gemini API
- GitHub Actions
- React
- Vite
- Node.js 24 LTS and npm
- ESLint

## Project Structure

- `backend` - Spring Boot API, matching logic, career readiness scoring, learning roadmap generation, AI integration, and tests
- `.github/workflows` - Automated CI configuration
- `frontend` - React interface, styling, and Vite development configuration

## API Endpoints

### Skill Matching

`POST /api/matches`

Returns matching career opportunities, readiness classifications, career readiness scores, and matching, missing, and unverified skills without an AI recommendation.

### Skill Matching with AI Advice

`POST /api/matches/with-advice`

Returns opportunity matches, career readiness scores, personalized 30/60/90-day learning roadmaps, and a Gemini-generated career recommendation when available. If AI advice is unavailable, the application provides fallback information while preserving the skill matches.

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

Career readiness scores are calculated based on the employee's skills relative to the requirements of each career opportunity.

The following weights are applied:

| Skill Classification | Credit |
| --- | --- |
| Verified | 100% |
| Unverified | 50% |
| Missing | 0% |

The total points earned are divided by the number of required skills, converted into a percentage, and rounded to the nearest whole number.

For example, an employee with one verified skill, one unverified skill, and one missing skill for an opportunity requiring three skills receives a career readiness score of 50%.

Opportunities with no required skills currently return a score of 0%.

The readiness score is intended to provide career development guidance and should not independently determine eligibility for employment or promotion.

## Personalized Learning Roadmaps

The Java backend generates a structured 30/60/90-day learning roadmap for each matched career opportunity based on the employee's missing and unverified skills.

The roadmap consists of three development periods:

- **Days 1-30:** Learning fundamental concepts.
- **Days 31-60:** Applying skills through hands-on exercises.
- **Days 61-90:** Building projects that demonstrate proficiency.

Employees who meet all skill requirements receive recommendations focused on maintaining and advancing their existing skills.

Learning roadmaps are generated independently of Google Gemini, allowing the application to provide structured development guidance without relying on the external AI service.

## AI Integration

GrowWithin AI uses the Google Gemini API to generate career development recommendations based on employee skills and opportunity matching results.

The application separates AI-generated recommendations from its deterministic skill matching, readiness scoring, and learning roadmap functionality. This separation reduces reliance on the external AI service and allows the application to continue providing career development guidance when Gemini is unavailable.

The following criteria are used to guide the evaluation of AI recommendation quality:

- Relevance to employee skills
- Alignment with available career opportunities
- Accuracy in addressing identified skill gaps
- Consistency with the application's intended purpose
- Reliability when processing different employee skill profiles
- Appropriate handling of verified and unverified skills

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

Repository access is required.

### Configure and Run the Backend

The Gemini API key must be stored in an environment variable. Do not add API keys to the repository.

From the repository root:

```bash
export GEMINI_API_KEY='your-api-key'
cd backend
sh mvnw spring-boot:run
```

Replace `your-api-key` with your actual key locally.

Without `GEMINI_API_KEY`, skill matching remains available, but AI advice returns a fallback.

The backend runs at http://localhost:8080.

### Test the API

The AI endpoint can be tested from a separate terminal with:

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

Start the backend using the instructions above. In a separate terminal, from the repository root:

```bash
cd frontend
npm ci
npm run dev
```

Open the URL printed by Vite, normally http://localhost:5173.

The development proxy forwards `/api` requests to the backend at http://localhost:8080. Keep both servers running.

## Application Usage

1. Open the GrowWithin AI interface.
2. Enter sample employee skills.
3. Select Verified or Unverified for each skill.
4. Select Find opportunities.
5. Review the available career opportunities and readiness classifications.
6. Review the career readiness percentage for each opportunity.
7. Review matching, missing, and unverified skills.
8. Review the personalized 30/60/90-day learning roadmap.
9. Review the AI-generated career recommendation when available.

When AI advice is unavailable, the interface displays a fallback message while retaining the skill-matching results. Readiness scoring and learning roadmap generation operate independently of the AI service.

For request and response formats, validation behavior, and frontend limitations, see the [Frontend documentation](frontend/README.md).

## Testing

The application includes automated backend tests covering:

- Employee skill validation
- Skill-to-opportunity matching
- Verified, unverified, and missing skill classification
- Career readiness scoring
- Personalized learning roadmap generation
- API controller behavior
- AI service fallback behavior

### Backend Testing

Run all backend tests from the repository root:

```bash
sh backend/mvnw -f backend/pom.xml test
```

GitHub Actions also runs the backend tests automatically for feature branch pushes and pull requests to main, according to the repository's workflow configuration.

### Frontend Testing

Run the frontend checks from the repository root:

```bash
cd frontend
npm ci
npm run build
npm run lint
```

These frontend checks are currently performed locally. The existing GitHub Actions workflow runs backend tests.

### Functional Testing

Final functional testing should verify the following:

- Successful submission of employee skills
- Accurate identification of verified, unverified, and missing skills
- Accurate career readiness calculations
- Appropriate career opportunity classifications
- Generation of personalized learning roadmaps
- Successful Gemini career recommendations
- Continued availability of core functionality when Gemini is unavailable
- Appropriate validation and error messages
- Responsive display across different screen sizes

Test coverage results and performance measurements should be recorded separately as part of the final project evidence.

## Continuous Integration and Deployment

GrowWithin AI uses GitHub Actions to automate backend testing and support collaborative development.

The development workflow includes:

1. Creating feature branches.
2. Implementing and testing changes.
3. Submitting pull requests.
4. Conducting peer code reviews.
5. Reviewing automated test results.
6. Addressing identified issues.
7. Integrating approved changes into the main branch.

The backend workflow configuration is available in [backend-ci.yml](.github/workflows/backend-ci.yml).

Workflow execution results are available through the repository's [GitHub Actions](https://github.com/growwithin-ai-team/growwithin-ai/actions) page.

Additional development and collaboration evidence can be found in the following locations:

- [Pull Requests and Peer Reviews](https://github.com/growwithin-ai-team/growwithin-ai/pulls?q=is%3Apr)
- [Commit History](https://github.com/growwithin-ai-team/growwithin-ai/commits/main/)
- [Repository Issues](https://github.com/growwithin-ai-team/growwithin-ai/issues)

Continuous integration is implemented for the backend. Automated frontend checks and production deployment remain areas for further development.

## Security and Ethics

### API Key Protection

Gemini API keys are retrieved from backend environment variables and must never be stored in source control or frontend code.

### Input Validation and Reliability

The application includes employee skill input validation and fallback functionality to maintain availability when the external AI service is unavailable.

The AI integration includes timeout and fallback handling to reduce the impact of unsuccessful or delayed AI requests.

### Data Privacy

Only fictional employee data should be used for demonstrations and testing. The current application does not require actual employee records or confidential company information.

### Fairness and Transparency

GrowWithin AI distinguishes between verified, unverified, and missing skills to promote transparency in career readiness assessments.

Verification statuses are manually selected within the current application and do not represent independently validated credentials.

The career readiness scoring methodology is documented so users can understand how percentages are calculated.

### Responsible AI Use

AI-generated recommendations and career readiness scores are intended to support professional development. They are not intended to replace human judgment or independently determine employment, promotion, or compensation decisions.

## Team and Individual Contributions

### Anastasiia Korpusova

**Integration Lead and Co-Lead Architect**

- Google Gemini API integration
- AI recommendation generation and fallback functionality
- Career readiness scoring
- Personalized learning roadmap implementation
- Backend testing and integration
- Peer code reviews
- Technical documentation

### Janae Henry

**Interface Designer and Co-Lead Architect**

- Skill-to-opportunity matching logic
- Employee skill validation
- REST API development and interface specifications
- Frontend development and integration
- Unit and controller testing
- Security and ethical risk assessments
- Peer code reviews
- Technical documentation

### Shared Responsibilities

- System architecture and design decisions
- Repository management
- Iterative development and integration
- Quality assurance
- Technical debt identification
- Final application documentation and delivery

## Application Status

GrowWithin AI includes a responsive React interface connected to a Spring Boot backend that provides employee skill matching, career readiness scoring, personalized learning roadmaps, and Gemini-generated career advice.

Previous frontend testing confirmed that skill matches remain visible when AI advice is unavailable. Live Gemini advice was also successfully verified through the React frontend using sample employee skills.

The application demonstrates an integrated approach to workforce development through deterministic skill analysis and AI-assisted career recommendations.

## Known Limitations and Technical Debt

### Current Limitations

- Career opportunities are based on sample data.
- Employee skill verification statuses are manually selected.
- Employee profiles and results are not saved.
- Learning roadmaps currently address a maximum of three distinct skill gaps.
- Learning roadmaps do not differentiate between learning activities and skill verification activities.
- Production hosting and API routing have not been implemented.

### Future Improvements

- Expand learning roadmaps to accommodate additional skill gaps.
- Differentiate learning activities for missing skills from verification activities for unverified skills.
- Expand automated test coverage for career readiness calculations.
- Add integration tests to verify that readiness scores and learning roadmaps remain available when Gemini advice is unavailable.
- Extend GitHub Actions to include frontend build and lint checks.
- Implement rate limiting and appropriate request size restrictions to further protect the AI endpoint.
- Implement persistent employee profiles.
- Implement automated deployment and production hosting.

### Dependency Security

Previous frontend dependency audits identified five high-severity vulnerabilities involving Vite and picomatch. These findings were recorded as technical debt.

An updated dependency audit is required to determine their current status and appropriate remediation.

Run the following command from the frontend directory to review current dependency vulnerabilities:

```bash
npm audit
```

## Documentation

- [Frontend Documentation](frontend/README.md)
- [Backend CI Workflow](.github/workflows/backend-ci.yml)
- [GitHub Actions](https://github.com/growwithin-ai-team/growwithin-ai/actions)
- [Pull Requests and Code Reviews](https://github.com/growwithin-ai-team/growwithin-ai/pulls?q=is%3Apr)
- [Commit History](https://github.com/growwithin-ai-team/growwithin-ai/commits/main/)

## Academic Project

GrowWithin AI was developed as a collaborative capstone project for CMSC 495 at the University of Maryland Global Campus.

The project demonstrates modular software architecture, iterative development, AI integration, collaborative version control, automated testing, responsible AI practices, and professional software documentation.
