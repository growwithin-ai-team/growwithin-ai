# GrowWithin AI Security and Ethics

## 1. Overview

GrowWithin AI incorporates security and responsible AI practices to protect application functionality, promote transparency, and support fair career development recommendations.

## 2. Implemented Security Controls

| Security Control | Implementation |
| --- | --- |
| API key protection | Gemini credentials are retrieved from backend environment variables. |
| Input validation | Employee skill requests are validated before processing. |
| Null entry protection | Null skill entries are rejected to prevent processing failures. |
| Connection timeout | A five-second connection timeout limits delays when establishing AI service connections. |
| Read timeout | A ten-second read timeout limits delays while waiting for AI responses. |
| Fallback handling | Core application results remain available when Gemini advice cannot be obtained. |
| Data privacy | Fictional employee information is used for testing and demonstrations. |

## 3. Security Risk Assessment

During Unit 6, the team evaluated security risks using the STRIDE threat modeling framework.

A denial-of-service risk was identified within the `/api/matches/with-advice` endpoint because repeated requests could consume backend resources and external AI service capacity.

Recommended mitigations include:

- Implementing API rate limiting.
- Restricting request sizes and skill list lengths.
- Monitoring excessive or unsuccessful API requests.
- Maintaining AI timeout and fallback controls.

Rate limiting and additional request restrictions remain recommended security improvements.

## 4. Dependency Security

An earlier frontend dependency audit identified five high-severity vulnerabilities involving Vite and picomatch.

Dependency security was identified as an area of technical debt during development. Remediation requires dependency updates, compatibility verification, and regression testing.

The earlier findings are historical results and do not establish the current vulnerability status of the integrated application.

Dependency security is addressed further in the [Technical Debt Documentation](TECHNICAL_DEBT.md).

## 5. Ethical Considerations

### Fairness and Non-Discrimination

The team identified a potential fairness concern involving employees whose skills had not been formally verified.

Treating unverified skills as missing skills could disadvantage employees who possess relevant knowledge but lack documented credentials or access to formal verification opportunities.

The updated implementation addresses this concern through:

- Partial readiness credit for unverified skills.
- Separate classification of verified, unverified, and missing skills.
- Practical assessments and portfolio evidence recommendations.
- Development plans that address all identified skill gaps.

These measures support the principles of fairness and non-discrimination described in Section 1.4 of the ACM Code of Ethics.

### Transparency

Career readiness scores are calculated using documented, deterministic rules.

| Skill Classification | Credit |
| --- | --- |
| Verified | 100% |
| Unverified | 50% |
| Missing | 0% |

Users can review the skill classifications associated with each opportunity and understand how the readiness score was calculated.

The selected weights represent a simplified assessment of skill alignment rather than a comprehensive evaluation of professional ability.

### Human Oversight

Google Gemini provides supplemental career development recommendations.

AI-generated recommendations and career readiness scores must not independently determine hiring, promotion, compensation, or employment eligibility.

Human review remains necessary to evaluate recommendations for accuracy, relevance, and fairness.

### Privacy

The prototype uses fictional employee information and sample career opportunities.

Employee profiles and results are not currently persisted.

Users should not submit confidential employee records or sensitive personal information to the application.

## 6. Outstanding Security and Ethical Considerations

Before production deployment, additional controls should be considered:

- Authentication and authorization.
- API rate limiting.
- Request size restrictions.
- Independent skill verification.
- Secure production hosting and HTTPS.
- Security monitoring and logging.
- Broader fairness and bias testing.
- Employee data protection and retention policies.

The current implementation demonstrates responsible development practices but does not establish enterprise-level security or regulatory compliance.

## References

- [ACM Code of Ethics and Professional Conduct](https://www.acm.org/code-of-ethics)
- [Microsoft STRIDE Threat Modeling](https://learn.microsoft.com/en-us/azure/security/develop/threat-modeling-tool-threats)
- [OWASP API Security Project](https://owasp.org/www-project-api-security/)

## Related Documentation

- [System Architecture](ARCHITECTURE.md)
- [API Documentation](API.md)
- [Testing Documentation](TESTING.md)
- [Main Project README](../README.md)
