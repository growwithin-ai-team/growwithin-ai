# GrowWithin AI User Manual

## 1. Introduction

GrowWithin AI is a workforce development application designed to help employees identify internal career opportunities based on their existing skills, evaluate their career readiness, and develop a plan for professional growth.

The application combines skill matching, career readiness scoring, personalized learning roadmaps, and AI-generated recommendations to support informed career development decisions.

## 2. Getting Started

To access GrowWithin AI, open the application in a web browser.

For local installations, the application is normally available at:

http://localhost:5173

Both the frontend and backend must be running before using the application.

For setup instructions, see the [Installation Guide](INSTALLATION.md).

## 3. Entering Employee Skills

The application allows employees to enter their current professional and technical skills.

1. Enter a skill name in the provided input field.
2. Select the appropriate verification status.
3. Add additional skill entries as needed.
4. Review the entered information before submitting.

Example skills include:

- Java
- Git
- REST APIs
- SQL
- React

Use fictional employee information when testing or demonstrating the application.

### Skill Verification Status

Each skill must be assigned a verification status.

| Status | Description |
| --- | --- |
| Verified | A skill identified as having demonstrated proficiency. |
| Unverified | A skill the employee possesses but has not demonstrated or independently verified. |

Verification status is manually selected in the current application. GrowWithin AI does not independently verify professional experience, certifications, or credentials.

## 4. Finding Career Opportunities

After entering the employee skills:

1. Select **Find opportunities**.
2. Wait for the application to process the request.
3. Review the returned career opportunities.

The application compares the submitted skills against the requirements of available internal career opportunities.

Each opportunity includes a readiness classification, career readiness score, skill analysis, and personalized learning roadmap.

## 5. Understanding Career Readiness

### Readiness Classifications

| Classification | Description |
| --- | --- |
| Ready Now | The employee meets the required skill criteria for the opportunity. |
| Growth Opportunity | Additional skill development or verification is needed. |

### Career Readiness Score

The career readiness score represents how closely an employee's skills align with the requirements of a career opportunity.

Scores range from 0% to 100%.

The calculation assigns the following credit:

| Skill Classification | Credit |
| --- | --- |
| Verified | 100% |
| Unverified | 50% |
| Missing | 0% |

For example, if a career opportunity requires three skills and the employee has one verified skill, one unverified skill, and one missing skill, the resulting readiness score is 50%.

A higher readiness score indicates greater alignment with the required skills. It does not guarantee employment, promotion, or selection for an opportunity.

## 6. Understanding Skill Analysis

Each career opportunity identifies three skill categories.

### Matching Skills

Verified employee skills that satisfy the requirements of the opportunity.

### Missing Skills

Required skills that are not present in the employee's submitted skill profile.

### Unverified Skills

Required skills that are present in the employee's profile but have not been verified.

Employees can use this information to identify strengths, development needs, and opportunities to demonstrate existing proficiency.

## 7. Using Personalized Learning Roadmaps

GrowWithin AI provides a structured 30/60/90-day learning roadmap for each career opportunity.

The roadmap includes activities for all identified missing and unverified skills.

Missing skills receive learning and development activities. Unverified skills receive activities focused on demonstrating and documenting proficiency.

### Development Periods

| Period | Missing Skills | Unverified Skills |
| --- | --- | --- |
| Days 1-30 | Learn fundamental concepts | Complete practical assessments |
| Days 31-60 | Complete hands-on exercises | Apply skills in real-world tasks |
| Days 61-90 | Demonstrate skills in documented portfolio projects | Document evidence of proficiency |

### Example Learning Roadmap

An employee interested in a Software Engineer opportunity has the following skill gaps:

- REST APIs: Missing
- Git: Unverified

The application generates the following activities:

**Days 1-30**

- Learn the fundamentals of REST APIs.
- Validate Git skills through a practical assessment.

**Days 31-60**

- Complete hands-on exercises using REST APIs.
- Apply Git in a real-world task.

**Days 61-90**

- Demonstrate REST API skills in a documented portfolio project.
- Document evidence of Git proficiency in a portfolio.

Employees who meet all required skill criteria receive recommendations focused on maintaining existing skills, building a portfolio project, and preparing for advanced career opportunities.

The roadmap is a suggested development plan. Employees may adjust their activities and timelines according to their individual circumstances.

## 8. Understanding AI Career Advice

GrowWithin AI uses Google Gemini to provide additional career development recommendations based on employee skills and opportunity matching results.

AI-generated advice may help employees interpret their results and identify areas for professional development.

The AI recommendation supplements the application's deterministic skill analysis. It does not calculate career readiness scores or generate the structured learning roadmaps.

Employees should review AI-generated advice for accuracy and relevance before acting on it.

## 9. Using the Application When AI Is Unavailable

GrowWithin AI can continue providing core functionality when Google Gemini is unavailable.

The application continues to display:

- Career opportunity matches
- Career readiness classifications
- Career readiness scores
- Matching skills
- Missing skills
- Unverified skills
- Personalized learning roadmaps

A fallback message is displayed in place of live AI-generated advice.

Employees can continue reviewing their career opportunities and development plans without the external AI service.

## 10. Troubleshooting

| Issue | Recommended Action |
| --- | --- |
| A skill name is missing | Complete all required skill fields before submitting. |
| Results do not appear | Review the submitted information and try again. |
| A connection error appears | Confirm that the backend is running and available. |
| AI advice is unavailable | Continue using the matching results and learning roadmaps. |
| The application cannot be opened | Confirm that the frontend server is running and use the correct application URL. |

For technical setup and configuration issues, refer to the [Installation Guide](INSTALLATION.md).

## 11. Privacy and Responsible Use

GrowWithin AI is intended to support professional development and career exploration.

Users should:

- Use fictional employee information during demonstrations and testing.
- Avoid submitting confidential or sensitive employee information.
- Review AI-generated recommendations before acting on them.
- Treat readiness scores as indicators of skill alignment rather than definitive assessments of professional ability.
- Use human judgment when making employment or career development decisions.

The application is not intended to independently determine hiring, promotion, compensation, or employment eligibility.

## 12. Current Limitations

- Available career opportunities are based on sample data.
- Skill verification statuses are manually selected.
- Employee profiles and results are not saved.
- Live AI-generated recommendations depend on Google Gemini availability.
- The application is currently configured for local operation and demonstration.

Users should retain any development recommendations they wish to reference later, as the application does not currently save results.

## 13. Related Documentation

- [Main Project README](../README.md)
- [Installation Guide](INSTALLATION.md)
- [Frontend Documentation](../frontend/README.md)
- [API Documentation](API.md)
