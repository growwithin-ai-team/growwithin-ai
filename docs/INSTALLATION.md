# GrowWithin AI Installation Guide

## Overview

This guide provides instructions for installing, configuring, and running GrowWithin AI in a local development environment.

The application consists of a Java Spring Boot backend and a React frontend, with Google Gemini providing AI-generated career development recommendations.

## 1. System Requirements

Install the following software before setting up the application:

| Software | Required Version |
| --- | --- |
| Java Development Kit (JDK) | 21 |
| Node.js | 24 LTS |
| npm | Included with Node.js |
| Git | Current stable version |
| Maven | Included through Maven Wrapper |
| Google Gemini API key | Optional for live AI recommendations |

Recommended development tools:

- Visual Studio Code or IntelliJ IDEA
- GitHub Desktop
- Postman

## 2. Verify Prerequisites

Open a terminal and verify that the required software is installed.

```bash
java -version
node -v
npm -v
git --version
```

Confirm that Java 21 and Node.js 24 are available before continuing.

## 3. Clone the Repository

Clone the GrowWithin AI repository:

```bash
git clone https://github.com/growwithin-ai-team/growwithin-ai.git
cd growwithin-ai
```

Repository access is required.

Alternatively, use GitHub Desktop to clone the repository.

## 4. Configure the Gemini API Key

A Google Gemini API key is required for live AI-generated recommendations.

Obtain an API key through Google AI Studio:

https://aistudio.google.com/

The API key must be configured as a backend environment variable.

### Bash or Git Bash

```bash
export GEMINI_API_KEY='your-api-key'
```

### Windows PowerShell

```powershell
$env:GEMINI_API_KEY = "your-api-key"
```

Replace `your-api-key` with the actual API key.

Never commit API keys to the repository or include them in frontend source code.

The application can run without an API key. Deterministic skill matching, career readiness scoring, and learning roadmaps remain available through the fallback functionality.

## 5. Start the Backend

From the repository root, navigate to the backend directory.

```bash
cd backend
```

### Bash or Git Bash

```bash
sh mvnw spring-boot:run
```

### Windows PowerShell

```powershell
.\mvnw.cmd spring-boot:run
```

The Maven Wrapper downloads the required backend dependencies and starts the Spring Boot application.

The backend runs at:

http://localhost:8080

Keep this terminal running while using the application.

## 6. Start the Frontend

Open a separate terminal at the repository root.

Navigate to the frontend directory and install the dependencies.

```bash
cd frontend
npm ci
```

Start the Vite development server.

```bash
npm run dev
```

Open the URL displayed in the terminal, normally:

http://localhost:5173

The Vite development proxy forwards API requests to the backend on port 8080.

Both the backend and frontend servers must remain running.

## 7. Verify the Installation

After starting both servers:

1. Open the frontend in a web browser.
2. Enter Java as a sample employee skill.
3. Select Verified as its verification status.
4. Enter Git as an additional skill.
5. Select Unverified as its verification status.
6. Select Find opportunities.
7. Confirm that career opportunity results appear.
8. Verify that readiness scores and learning roadmaps are displayed.
9. Confirm that either Gemini-generated advice or fallback information is available.

Use fictional employee information during testing.

## 8. Run Automated Tests

### Backend Tests

From the backend directory:

Bash or Git Bash:

```bash
sh mvnw test
```

Windows PowerShell:

```powershell
.\mvnw.cmd test
```

### Frontend Build and Lint Checks

From the frontend directory:

```bash
npm run build
npm run lint
```

The frontend production build is generated in the `dist` directory.

## 9. Dependency Security Check

To review frontend dependencies for known vulnerabilities, run the following command from the frontend directory:

```bash
npm audit
```

Review reported vulnerabilities before applying dependency updates.

After updating dependencies, repeat the frontend build, lint checks, and functional testing.

## 10. Troubleshooting

| Issue | Possible Cause | Recommended Action |
| --- | --- | --- |
| Java command not recognized | JDK is missing or not configured | Install JDK 21 and verify the PATH configuration. |
| Incorrect Java version | Another JDK is active | Review JAVA_HOME and the active Java version. |
| npm command not recognized | Node.js is missing | Install Node.js 24 LTS. |
| Backend fails to start | Port 8080 is occupied or a configuration error exists | Review the terminal output and resolve the reported issue. |
| Frontend dependencies fail to install | Dependency or Node.js version issue | Verify Node.js and npm versions, then retry npm ci. |
| Frontend cannot retrieve results | Backend is not running or API connection failed | Confirm the backend is running on port 8080. |
| Gemini advice is unavailable | Missing API key, invalid credentials, or provider availability | Verify the backend environment variable and service availability. |
| Frontend URL is unavailable | Vite server is not running or is using another port | Open the URL displayed in the frontend terminal. |

## 11. Stop the Application

Press `Ctrl + C` in each terminal running the backend and frontend.

## 12. Production Deployment Considerations

The current installation process supports local development and demonstration.

Production deployment requires additional configuration, including:

- Backend hosting
- Frontend hosting
- Production API routing
- Secure environment variable management
- HTTPS configuration
- Monitoring and logging
- Automated deployment processes

Local installation does not constitute production deployment.

## Related Documentation

- [Main Project README](../README.md)
- [Frontend Documentation](../frontend/README.md)
- [API Documentation](API.md)
