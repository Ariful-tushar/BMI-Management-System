# -------------------------------
# Jetty-based runtime for Railway
# -------------------------------
FROM eclipse-temurin:17-jdk
WORKDIR /app

# Copy your already-built WAR from your repo root (same folder as pom.xml)
COPY SOA_PROJECT_BMI_TASK2_2.war app.war

# Copy web resources if needed (optional)
COPY src/main/webapp ./webapp

# Environment and port setup
ENV PORT=8080
EXPOSE 8080

# Run the Jetty embedded server
CMD ["java", "-cp", "app.war", "API.BMIServer"]
