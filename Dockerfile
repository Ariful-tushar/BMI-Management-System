FROM eclipse-temurin:17-jdk

WORKDIR /app

# Copy everything you need
COPY . .
COPY target/dependency ./dependency

ENV PORT=8080
EXPOSE 8080

# ✅ Run with full classpath including dependency jars
CMD ["java", "-cp", "SOA_PROJECT_BMI_TASK2_2.war:target/classes:dependency/*", "API.BMIServer"]
