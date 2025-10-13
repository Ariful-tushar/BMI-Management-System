# ---------- Build stage ----------
FROM maven:3.9.8-eclipse-temurin-21 AS builder
WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests -Djaxws.skip=true

# ---------- Run stage ----------
FROM eclipse-temurin:21-jdk
WORKDIR /app

# Copy the WAR built in previous stage
COPY --from=builder /app/target/SOA_PROJECT_BMI_TASK2_2.war /app/app.war

# Railway provides a dynamic port
ENV PORT=8080
EXPOSE ${PORT}

# Start your app using Jetty Runner
RUN mkdir /opt/jetty && \
    wget -qO /opt/jetty/jetty-runner.jar https://repo1.maven.org/maven2/org/eclipse/jetty/jetty-runner/9.4.51.v20230217/jetty-runner-9.4.51.v20230217.jar

CMD ["sh", "-c", "java -jar /opt/jetty/jetty-runner.jar --port ${PORT} /app/app.war"]
