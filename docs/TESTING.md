# GrowWithin AI Testing Documentation

## 1. Testing Overview

Testing for GrowWithin AI focuses on functional accuracy, application reliability, input validation, component integration, and AI fallback behavior.

The testing strategy combines automated backend tests, frontend build and lint checks, API testing, and manual application testing.

Testing is conducted using fictional employee skills and sample career opportunities.

## 2. Testing Tools

| Tool | Purpose |
| --- | --- |
| JUnit 5 | Automated Java unit testing |
| Spring Boot Testing | Backend and controller testing |
| Maven | Test execution and dependency management |
| GitHub Actions | Automated continuous integration |
| Postman | REST API testing |
| cURL | Command-line API testing |
| ESLint | Frontend code quality checks |
| Vite | Frontend build verification |
| Web Browser | Manual application and interface testing |

## 3. Automated Backend Testing

### SkillMatchingServiceTest

Tests the deterministic skill matching and career readiness functionality.

Testing areas include:

- Identification of verified matching skills.
- Identification of missing required skills.
- Identification of unverified skills.
- Career readiness classifications.
- Weighted career readiness calculations.
- Readiness scoring edge cases.

### LearningRoadmapServiceTest

Tests personalized learning roadmap generation.

Testing areas include:

- Generation of three development periods.
- Inclusion of missing skills.
- Inclusion of unverified skills.
- Proficiency validation recommendations.
- Inclusion of more than three skill gaps.
- Roadmaps for employees who meet all skill requirements.
- Progressive development activities for a single missing skill.

### MatchControllerTest

Tests REST API behavior and component integration.

Testing areas include:

- Employee skill request validation.
- Rejection of invalid skill entries.
- API response structures.
- Availability of matching results during AI fallback.
- Availability of readiness scores and learning roadmaps during AI fallback.

### AI Integration Testing

Tests the application's behavior when AI-generated career advice cannot be obtained.

Testing areas include:

- External service failure handling.
- Fallback recommendation generation.
- Preservation of deterministic application results.

## 4. Functional Test Plan

The following test cases define expected application behavior. Final execution results should be recorded using the integrated application.

| Test ID | Test Scenario | Expected Result |
| --- | --- | --- |
| FT-01 | Submit valid employee skills | Career opportunities are returned. |
| FT-02 | Submit verified matching skills | Skills appear under matching skills. |
| FT-03 | Submit unverified required skills | Skills appear under unverified skills. |
| FT-04 | Omit a required skill | The required skill appears under missing skills. |
| FT-05 | Meet all required skill criteria | Opportunity is classified as READY_NOW. |
| FT-06 | Have missing or unverified required skills | Opportunity is classified as GROWTH_OPPORTUNITY. |
| FT-07 | All required skills verified | Readiness score is 100%. |
| FT-08 | All required skills unverified | Readiness score is 50%. |
| FT-09 | All required skills missing | Readiness score is 0%. |
| FT-10 | One verified, one unverified, and one missing skill | Readiness score is 50%. |
| FT-11 | Submit an empty employee skill list | Request is rejected. |
| FT-12 | Submit a null skill entry | Request is rejected. |
| FT-13 | Submit a blank skill name | Validation prevents processing. |
| FT-14 | Request a learning roadmap | Three development periods are returned. |
| FT-15 | Employee has more than three skill gaps | All identified skill gaps are included. |
| FT-16 | Employee has an unverified skill | Roadmap includes proficiency validation activities. |
| FT-17 | Employee has one missing skill | Roadmap includes progressive activities throughout all three periods. |
| FT-18 | Employee meets all skill requirements | Roadmap recommends skill maintenance and advancement. |
| FT-19 | Gemini service is available | AI-generated career advice is returned. |
| FT-20 | Gemini service is unavailable | Fallback advice and core application results remain available. |

## 5. Frontend Testing

Frontend verification focuses on correct application behavior and presentation of backend results.

| Test ID | Test Scenario | Expected Result |
| --- | --- | --- |
| UI-01 | Open the application | Employee skill entry interface loads. |
| UI-02 | Add employee skills | Additional skill entries are available. |
| UI-03 | Select verification status | Selected status is retained. |
| UI-04 | Submit employee skills | Loading state appears while processing. |
| UI-05 | Review career opportunities | Opportunity titles and readiness classifications appear. |
| UI-06 | Review readiness scores | Percentage and progress bar are displayed. |
| UI-07 | Review learning roadmaps | All three development periods are displayed. |
| UI-08 | Review AI advice | Recommendation or fallback information is displayed. |
| UI-09 | Submit invalid input | Appropriate validation feedback appears. |
| UI-10 | Backend is unavailable | Connection error is displayed. |
| UI-11 | View application on a smaller screen | Layout adjusts to available screen space. |

## 6. AI Recommendation Quality Evaluation

AI-generated career recommendations should be evaluated using fictional employee profiles and the following criteria:

| Criterion | Evaluation |
| --- | --- |
| Relevance | Recommendations relate to the submitted employee skills. |
| Accuracy | Recommendations accurately reflect identified skill gaps. |
| Opportunity alignment | Recommendations align with available career opportunities. |
| Fairness | Recommendations distinguish missing skills from unverified skills. |
| Consistency | Recommendations remain aligned with deterministic matching results. |
| Responsible use | Recommendations provide guidance rather than independent employment decisions. |

The original project plan established the following evaluation targets:

- Evaluate ten fictional employee profiles.
- Identify reasonable primary recommendations for at least eight of the ten profiles.
- Correctly identify expected missing skills for at least eight of the ten profiles.
- Ensure recommended opportunities and training resources align with the approved catalog.

These targets represent planned acceptance criteria rather than measured final results.

## 7. Peer Review and Test Refinement

Peer review contributed directly to improvements in application testing.

| Identified Concern | Corrective Action |
| --- | --- |
| Null employee skill entries could cause processing failures. | Additional validation and controller testing were introduced. |
| Delayed Gemini responses could affect application availability. | Timeout handling and fallback testing were introduced. |
| Learning roadmaps omitted skill gaps beyond the initial three. | Roadmap generation was revised and a multiple-skill test was added. |
| Missing and unverified skills received similar activities. | Separate development and verification activities were implemented and tested. |
| Readiness scoring required additional edge-case testing. | Additional scoring tests were introduced. |
| AI fallback testing needed to include new application features. | Controller testing was expanded to include readiness scores and learning roadmaps. |
| A single missing skill required more progressive guidance. | Roadmap activities were expanded across all three development periods and an additional test was introduced. |

The corrective changes demonstrate the use of peer feedback to improve application functionality and automated test coverage.

## 8. Running the Backend Tests

From the repository root using Bash or Git Bash:

```bash
sh backend/mvnw -f backend/pom.xml test
```

Alternatively, using Windows PowerShell:

```powershell
cd backend
.\mvnw.cmd test
```

Maven Surefire test execution reports are normally generated in:

`backend/target/surefire-reports/`

These reports provide test execution information, including test counts, failures, errors, and skipped tests.

## 9. Running Frontend Checks

From the repository root:

```bash
cd frontend
npm ci
npm run build
npm run lint
```

To review dependency vulnerabilities:

```bash
npm audit
```

Dependency audit findings should be documented separately from functional test results.

## 10. Reported Automated Test Results

| Development Stage | Tests Reported Passing |
| --- | --- |
| Career development refinement, PR #9 | 13 |
| Subsequent learning roadmap enhancement | 14 |

PR #9 reported zero failures and zero errors.

The subsequent roadmap enhancement introduced an additional test for progressive development activities.

These results were reported through the development and pull request process. Final test results should be collected from the integrated release.

## 11. Code Coverage Reporting

Code coverage measures the extent to which automated tests execute application source code.

The final coverage report should include available measurements for:

- Instruction coverage
- Line coverage
- Branch coverage
- Method coverage
- Class coverage

JaCoCo can be used with Maven to generate Java code coverage reports.

Passing automated tests does not independently establish a code coverage percentage.

Actual coverage measurements must be obtained from an executed coverage report.

## 12. Final Release Test Evidence

The final testing evidence should include:

- Maven automated test execution results.
- Code coverage report.
- GitHub Actions workflow results.
- Frontend build results.
- Frontend lint results.
- Dependency audit results.
- API request and response examples.
- Functional application screenshots.
- AI recommendation and fallback testing results.

## 13. Testing Limitations

The current testing scope uses fictional employee information and sample career opportunities.

Testing does not establish production readiness, enterprise scalability, independent employee credential verification, or the suitability of AI recommendations for autonomous employment decisions.

Additional production, security, accessibility, and scalability testing would be necessary before real-world deployment.

## Related Documentation

- [Main Project README](../README.md)
- [API Documentation](API.md)
- [Frontend Documentation](../frontend/README.md)
- [Installation Guide](INSTALLATION.md)
- [CI/CD Documentation](CI_CD.md)
- [Backend Test Source Code](../backend/src/test)
