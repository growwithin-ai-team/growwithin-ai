# GrowWithin AI Performance Benchmarks

## 1. Overview

Performance testing evaluates the responsiveness, reliability, and efficiency of GrowWithin AI.

The application combines deterministic Java processing with an external AI service. Performance measurements distinguish between core application processing and the additional time required to generate AI recommendations.

## 2. Performance Objectives

The original project plan established the following performance and quality objectives:

| Metric | Target |
| --- | --- |
| Standard API response time | Within 2 seconds |
| AI-assisted response time | Normally within 10 seconds |
| Valid structured AI responses | At least 90% |
| Relevant primary recommendations | At least 8 out of 10 fictional profiles |
| Accurate identification of expected missing skills | At least 8 out of 10 fictional profiles |
| Application reliability | Preserve core functionality during AI service failures |

These objectives provide the baseline for evaluating the final implementation.

## 3. Testing Environment

Performance testing is conducted using the locally integrated application.

| Component | Configuration |
| --- | --- |
| Backend | Java 21 and Spring Boot 4 |
| Backend build management | Maven |
| Frontend | React and Vite |
| Frontend tooling | Node.js 24 LTS and npm |
| AI provider | Google Gemini |
| Backend address | localhost:8080 |
| Frontend address | localhost:5173 |
| Test data | Fictional employee skills and sample opportunities |

Performance results may vary depending on hardware, network conditions, external service availability, and application configuration.

## 4. Performance Measurement Tools

| Tool | Purpose |
| --- | --- |
| Postman | API response time measurement |
| cURL | HTTP request timing |
| Browser Developer Tools | Frontend network and loading analysis |
| Maven | Build and test execution |
| GitHub Actions | Automated workflow execution monitoring |

## 5. Deterministic API Performance

The standard skill matching endpoint performs employee skill analysis without requesting an external AI recommendation.

Endpoint:

`POST /api/matches`

This endpoint evaluates the performance of:

- Employee skill validation
- Skill-to-opportunity matching
- Skill classification
- Career readiness calculations

### Example Benchmark Command

From Bash or Git Bash:

```bash
curl -s -o /dev/null \
  -w "HTTP Status: %{http_code}\nTotal Time: %{time_total} seconds\n" \
  -X POST http://localhost:8080/api/matches \
  -H "Content-Type: application/json" \
  -d '{
    "employeeSkills": [
      {"name": "Java", "verificationStatus": "VERIFIED"},
      {"name": "Git", "verificationStatus": "UNVERIFIED"}
    ]
  }'
```

The command reports the HTTP response status and total request duration.

## 6. AI-Assisted API Performance

Endpoint:

`POST /api/matches/with-advice`

This endpoint includes deterministic skill analysis, career readiness scoring, personalized learning roadmaps, and Gemini-generated recommendations.

### Example Benchmark Command

```bash
curl -s -o /dev/null \
  -w "HTTP Status: %{http_code}\nTotal Time: %{time_total} seconds\n" \
  -X POST http://localhost:8080/api/matches/with-advice \
  -H "Content-Type: application/json" \
  -d '{
    "employeeSkills": [
      {"name": "Java", "verificationStatus": "VERIFIED"},
      {"name": "Git", "verificationStatus": "UNVERIFIED"}
    ]
  }'
```

Live AI recommendations require a configured Gemini API key and an available external service.

The response body should also be inspected to confirm that `aiGenerated` is true during live AI testing.

## 7. AI Fallback Performance

Fallback testing evaluates application behavior when Gemini-generated advice is unavailable.

The application should continue returning:

- Career opportunity matches
- Career readiness scores
- Matching, missing, and unverified skills
- Personalized learning roadmaps
- Fallback advice

The same AI-assisted endpoint can be tested with the backend started without a Gemini API key.

The response should contain `aiGenerated` set to false while preserving the remaining application results.

Fallback response times should be recorded separately from successful live AI requests.

Testing without an API key verifies the missing-configuration fallback path. Testing external service timeouts or failures requires separate test scenarios.

## 8. Benchmark Methodology

Use the following procedure when conducting API performance measurements:

1. Start the backend application.
2. Send preliminary requests to allow the application to initialize.
3. Submit the same fictional employee profile for comparable tests.
4. Execute each benchmark scenario five times.
5. Record the HTTP response status and response time.
6. Verify that the returned response contains the expected application results.
7. Calculate the average, minimum, and maximum response times.
8. Compare the measurements against the established performance objectives.

Record unsuccessful requests separately rather than treating them as successful performance measurements.

## 9. API Benchmark Results

### Individual Measurements

| Run | Standard Matching | Live AI Advice | AI Fallback |
| --- | --- | --- | --- |
| 1 | Pending | Pending | Pending |
| 2 | Pending | Pending | Pending |
| 3 | Pending | Pending | Pending |
| 4 | Pending | Pending | Pending |
| 5 | Pending | Pending | Pending |

All response times should be recorded in seconds.

### Performance Summary

| Benchmark | Minimum | Maximum | Average | Target | Status |
| --- | --- | --- | --- | --- | --- |
| Standard skill matching | Pending | Pending | Pending | 2 seconds | Pending |
| AI-assisted matching | Pending | Pending | Pending | 10 seconds | Pending |
| AI fallback | Pending | Pending | Pending | Core functionality preserved | Pending |

Final measurements must be obtained from actual benchmark execution.

## 10. Frontend Performance

Frontend performance testing evaluates application loading, responsiveness, and presentation of API results.

Browser Developer Tools can be used to examine:

- Initial page loading time
- API request duration
- Network activity
- Frontend resource loading
- JavaScript errors
- Results rendering

The frontend production build can be generated using:

```bash
cd frontend
npm run build
```

Build duration and generated asset sizes may be recorded as supplemental performance evidence.

## 11. AI Recommendation Quality

The quality of AI-generated recommendations is evaluated separately from response speed.

Ten fictional employee profiles should be evaluated against the following criteria:

- Relevance to employee skills
- Alignment with available career opportunities
- Accuracy in identifying skill gaps
- Appropriate treatment of verified and unverified skills
- Consistency with deterministic application results
- Suitability for responsible career development guidance

### Evaluation Results

| Metric | Target | Actual Result |
| --- | --- | --- |
| Relevant primary recommendations | 8 out of 10 | Pending |
| Accurate identification of missing skills | 8 out of 10 | Pending |
| Valid structured AI responses | 90% | Pending |
| Alignment with available opportunities | 100% | Pending |

The original project plan also established alignment with approved training resources as a quality objective. Evaluation should account for the training resource functionality available in the final implementation.

## 12. Performance-Related Architectural Decisions

### Deterministic Skill Matching

Core skill analysis is performed using Java rather than relying entirely on an external AI service. This provides consistent results and avoids external AI processing for standard matching requests.

### AI Timeout Handling

The Gemini integration incorporates connection and read timeout handling to reduce the impact of delayed external responses.

Earlier peer review resulted in the implementation of a five-second connection timeout and a ten-second read timeout.

These configuration values are not equivalent to a guaranteed maximum total API response time.

### Independent Learning Roadmaps

Learning roadmaps are generated by the Java backend rather than Google Gemini.

This reduces reliance on the external AI service and allows structured development activities to remain available during AI fallback.

### Fallback Functionality

Fallback handling supports application reliability by preserving deterministic results when live AI advice is unavailable.

## 13. Performance Limitations

The current benchmark scope focuses on local application performance using fictional employee profiles.

The following areas require additional testing before production deployment:

- Concurrent user load
- Sustained high-volume API requests
- External AI service rate limits
- Memory and CPU utilization under load
- Large employee skill profiles
- Production network latency
- Database performance if persistent storage is introduced
- Performance regression testing

The current prototype does not establish enterprise-scale performance or production readiness.

## 14. Supporting Evidence

Performance evidence should include:

- Postman or cURL response time measurements
- Successful API response examples
- Live Gemini response measurements
- AI fallback response measurements
- Browser network performance results
- Frontend build results
- Completed benchmark tables

Supporting measurements and screenshots should correspond to the final integrated application.

## Related Documentation

- [Main Project README](../README.md)
- [API Documentation](API.md)
- [Testing Documentation](TESTING.md)
- [System Architecture](ARCHITECTURE.md)
- [CI/CD Documentation](CI_CD.md)
