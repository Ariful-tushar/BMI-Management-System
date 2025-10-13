# ---------- Build stage ----------
FROM maven:3.9.8-eclipse-temurin-21 AS builder
WORKDIR /app

# copy only the necessary sources
COPY pom.xml .
COPY src ./src

# build the WAR (skip tests for faster builds)
RUN mvn clean package -DskipTests -Djaxws.skip=true

# ---------- Run stage ----------
FROM eclipse-temurin:21-jdk
WORKDIR /app

# copy build output
COPY --from=builder /app/target/SOA_PROJECT_BMI_TASK2_2.war /app/SOA_PROJECT_BMI_TASK2_2.war
COPY --from=builder /app/target/classes /app/classes

# set Railway dynamic port
ENV PORT=8080
EXPOSE ${PORT}

# start Jetty-based server (replace API.BMIServer with your real main class)
CMD ["sh", "-c", "java -cp classes:SOA_PROJECT_BMI_TASK2_2.war API.BMIServer ${PORT}"]
