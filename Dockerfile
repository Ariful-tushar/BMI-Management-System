FROM eclipse-temurin:17-jdk
WORKDIR /app

# Copy compiled classes directly from your local target folder
COPY target/classes ./classes
COPY src/main/webapp ./webapp

# (Optional) copy other generated files
COPY bmi.wsdl ./bmi.wsdl

ENV PORT=8080
EXPOSE 8080

# Run your Jetty embedded main class
CMD ["java", "-cp", "classes", "API.BMIServer"]
