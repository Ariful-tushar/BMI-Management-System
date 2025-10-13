# Use OpenJDK 21 lightweight image
FROM eclipse-temurin:21-jdk

# Set working directory
WORKDIR /app

# Copy the compiled WAR and your server launcher class files
COPY target/SOA_PROJECT_BMI_TASK2_2.war /app/SOA_PROJECT_BMI_TASK2_2.war
COPY target/classes /app/classes

# Railway provides a dynamic port
ENV PORT=8080
EXPOSE ${PORT}

# Run Jetty embedded launcher
CMD ["sh", "-c", "java -cp classes:SOA_PROJECT_BMI_TASK2_2.war API.BMIServer ${PORT}"]
