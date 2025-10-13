# Use a lightweight JDK base image
FROM eclipse-temurin:17-jdk

# Set working directory
WORKDIR /app

# Copy compiled output (WAR + compiled classes)
COPY . .

# Railway provides PORT dynamically
ENV PORT=8080
EXPOSE 8080

# Run your BMIServer (Jetty-based)
CMD java -cp "target/classes:target/dependency/*:target/SOA_PROJECT_BMI_TASK2_2.war" API.BMIServer
