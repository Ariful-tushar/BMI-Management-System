# ---------- Base image ----------
FROM eclipse-temurin:17-jdk

# Set working directory inside container
WORKDIR /app

# Copy everything from your current project directory
COPY . .

# Railway dynamically assigns PORT
ENV PORT=8080
EXPOSE 8080

# Run your Jetty BMIServer manually
CMD java -cp "SOA_PROJECT_BMI_TASK2_2.war:target/classes:target/dependency/*" API.BMIServer
