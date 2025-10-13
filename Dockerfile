# -------------------------------
# 1️⃣ Build Stage - Maven builder
# -------------------------------
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copy project files
COPY pom.xml .
COPY src ./src

# Build the WAR file (will go into /app/target)
RUN mvn clean package -DskipTests

# -------------------------------
# 2️⃣ Run Stage - Lightweight runtime
# -------------------------------
FROM eclipse-temurin:17-jdk
WORKDIR /app

# Copy only built artifacts
COPY --from=build /app/target/SOA_PROJECT_BMI_TASK2_2.war app.war
COPY --from=build /app/target/dependency ./dependency

# Set environment variable
ENV PORT=8080
EXPOSE 8080

# Run your embedded Jetty server
CMD ["java", "-cp", "app.war:dependency/*", "API.BMIServer"]
