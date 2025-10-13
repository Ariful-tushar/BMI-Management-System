FROM tomcat:9.0-jdk17-temurin
WORKDIR /usr/local/tomcat

# Remove default app
RUN rm -rf webapps/*

# Copy prebuilt WAR into ROOT
COPY SOA_PROJECT_BMI_TASK2_2.war webapps/ROOT.war

# Allow Railway dynamic port
RUN sed -i 's/port="8080"/port="${PORT}"/g' conf/server.xml

EXPOSE 8080
CMD ["catalina.sh", "run"]
