# Angular and Spring Boot Integration

This document describes the integration of the Angular frontend with the Spring Boot backend.

## Changes Made

1. Added Node Gradle plugin to build.gradle
2. Created Gradle tasks for building the Angular application (Angular CLI is installed automatically as a project dependency)
3. Added a WebConfig class to handle Angular routing
4. Updated the Dockerfile to use Gradle buildAll command for building both frontend and backend
5. Angular application is built to and served from the "/static/browser" directory

## Building and Running

### Using Gradle

To build both the frontend and backend:
```
./gradlew buildAll
```

To run the application:
```
./gradlew bootRun
```

### Using Docker

```
docker build -t todo-qa-playground .
docker run -p 8080:8080 todo-qa-playground
```

The Angular application will be served at the root URL (http://localhost:8080/), and the API endpoints will continue to be available at /api/*. Note that while the Angular application is built to the "/static/browser" directory, the WebConfig class ensures it's still accessible from the root URL.