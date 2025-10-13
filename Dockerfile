# ---------- Build stage ----------
FROM maven:3.9.8-eclipse-temurin-21 AS builder
WORKDIR /app

COPY pom.xml .
COPY src ./src

# Just compile & copy dependencies
RUN mvn dependency:copy-dependencies && mvn compile

# ---------- Run stage ----------
FROM eclipse-temurin:21-jdk
WORKDIR /app

# Copy dependencies & compiled classes
COPY --from=builder /app/target/dependency /app/dependency
COPY --from=builder /app/target/classes /app/classes

# Railway dynamic port
ENV PORT=8080
EXPOSE ${PORT}

# Run Jetty server directly with dependencies
CMD ["sh", "-c", "java -cp 'classes:dependency/*' API.BMIServer"]
