# ---- Stage 1: Build Vue ----
FROM node:22-alpine AS frontend-build
WORKDIR /frontend
COPY frontend/package*.json ./
RUN npm ci
COPY frontend/ .
RUN npm run build

# ---- Stage 2: Build Spring Boot with Gradle ----
FROM gradle:8.14-jdk17-alpine AS backend-build
WORKDIR /app

COPY backend/build.gradle backend/settings.gradle ./
COPY backend/gradle ./gradle
COPY backend/src ./src

# Place the Vue build into Spring's static resources
COPY --from=frontend-build /frontend/dist ./src/main/resources/static

RUN gradle bootJar --no-daemon -x test

# ---- Stage 3: Runtime ----
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=backend-build /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
