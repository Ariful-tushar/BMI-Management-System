# Use OpenJDK
FROM eclipse-temurin:17-jdk

WORKDIR /app

# Copy Maven build outputs
COPY target/SOA_PROJECT_BMI_TASK2_2-0.0.1-SNAPSHOT.jar app.jar

# Railway sets dynamic port
ENV PORT=8080

# Run your Jetty server with dynamic port
CMD java -Dserver.port=${PORT} -cp app.jar API.BMIServer
