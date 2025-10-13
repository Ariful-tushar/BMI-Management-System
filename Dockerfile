# ---------- Build Stage ----------
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copy pom and source
COPY pom.xml .
COPY src ./src

# Package the WAR (skip tests and WSDL fetching)
RUN mvn clean package -DskipTests -Djaxws.skip=true

# ---------- Runtime Stage ----------
FROM tomcat:9.0-jdk17-temurin
WORKDIR /usr/local/tomcat

# Remove default ROOT app
RUN rm -rf webapps/*

# Copy built WAR from previous stage
COPY --from=build /app/target/*.war webapps/ROOT.war

# Railway dynamically assigns $PORT — update Tomcat to use it
RUN sed -i 's/port="8080"/port="${PORT}"/g' conf/server.xml

EXPOSE 8080
CMD ["catalina.sh", "run"]
