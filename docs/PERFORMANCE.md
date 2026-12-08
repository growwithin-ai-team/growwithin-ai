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
| Backend | Java 23.0.1 and Spring Boot 4.1.2 |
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

Fallback response times were measured separately from successful live AI requests.

Testing without an API key verifies the missing-configuration fallback path. Testing external service timeouts or failures requires separate test scenarios.

## 8. Benchmark Methodology

Performance testing was conducted on December 8, 2026, using the locally integrated application and cURL.

The same fictional employee profile was submitted across three benchmark scenarios:

- Standard deterministic skill matching.
- AI-assisted matching with Gemini configured.
- AI fallback without Gemini configuration.

Five sequential requests were executed for each scenario, producing 15 recorded API requests.

HTTP response codes and total request durations were recorded. AI-assisted responses were also evaluated using the `aiGenerated` response property to distinguish live Gemini recommendations from fallback advice.

Minimum, maximum, and average response times were calculated and compared against the original project performance objectives.

## 9. API Benchmark Results

Performance benchmarks were conducted on December 8, 2026, using the locally integrated application, cURL, and fictional employee skills.

### Individual Measurements

| Run | Standard Matching | AI-Assisted Matching | AI Fallback |
| --- | ---: | ---: | ---: |
| 1 | 0.215906 s | 1.468782 s | 0.037701 s |
| 2 | 0.028582 s | 9.083433 s | 0.004008 s |
| 3 | 0.003518 s | 1.123860 s (Fallback) | 0.027978 s |
| 4 | 0.027673 s | 5.987942 s | 0.018678 s |
| 5 | 0.014029 s | 8.880173 s | 0.022726 s |

All 15 API requests returned HTTP 200.

### Performance Summary

| Benchmark | Minimum | Maximum | Average | Target | Status |
| --- | ---: | ---: | ---: | --- | --- |
| Standard matching | 0.003518 s | 0.215906 s | 0.057942 s | 2 seconds | Met |
| Live AI matching | 1.468782 s | 9.083433 s | 6.355083 s | 10 seconds | Met |
| AI fallback | 0.004008 s | 0.037701 s | 0.022218 s | Successful fallback response | Met |

The live AI summary excludes the request that returned fallback advice.

### Reliability Results

| Metric | Result |
| --- | --- |
| Successful API requests | 15 of 15 |
| HTTP request success rate | 100% |
| Standard matching requests within target | 5 of 5 |
| AI-assisted requests within target | 5 of 5 |
| Successful live AI generations | 4 of 5 |
| Live AI generation rate | 80% |
| Dedicated fallback requests returning HTTP 200 | 5 of 5 |
| Backend startup time | 1.984 seconds |

### Analysis

Standard skill matching consistently completed within the established two-second performance target.

Live Gemini recommendations introduced additional processing time, with an average response time of approximately 6.36 seconds. All AI-assisted requests completed within the ten-second performance target, including the request that returned fallback advice.

The application maintained successful API responses when live AI advice was unavailable. The cause of the fallback during live AI testing was not established.

These results demonstrate local application responsiveness and successful fallback response handling under the tested conditions. They do not establish production scalability or recommendation accuracy.

### Supporting Evidence

- [Backend Startup](evidence/09-backend-startup.png)
- [Standard API Performance](evidence/10-standard-api-performance.png)
- [AI Fallback Performance](evidence/11-ai-fallback-performance.png)
- [Live AI Performance](evidence/12-live-ai-performance.png)


## 10. Frontend Performance

The frontend CI workflow successfully completed dependency installation, lint analysis, and production build validation in 13 seconds.

The frontend build step completed in approximately one second within the GitHub Actions environment.

These measurements represent build pipeline efficiency rather than browser rendering or end-user response times.

[Frontend Build and Lint Results](evidence/05-frontend-build-and-lint.png)

## 11. AI Recommendation Quality

Live Gemini integration testing produced AI-generated career recommendations for four of five requests, resulting in an 80% live AI generation rate and a 100% HTTP request success rate.

The remaining request returned fallback advice.

These measurements establish successful AI integration and fallback availability under the tested conditions. They do not establish recommendation accuracy, relevance, or fairness across different employee profiles.

The original recommendation quality objectives remain documented in the project acceptance criteria and testing documentation.

[AI-Assisted Performance Results](evidence/12-live-ai-performance.png)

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


## Related Documentation

- [Main Project README](../README.md)
- [API Documentation](API.md)
- [Testing Documentation](TESTING.md)
- [System Architecture](ARCHITECTURE.md)
- [CI/CD Documentation](CI_CD.md)
