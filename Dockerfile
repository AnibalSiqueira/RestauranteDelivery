# Stage 1: Build the WAR with Maven
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Cache dependencies first (faster rebuilds)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Build the application
COPY src ./src
RUN mvn package -DskipTests

# Stage 2: Run on Tomcat (Servlet 6.1 / Jakarta EE 10 compatible)
FROM tomcat:11-jdk21-temurin

# Deploy the WAR as the root application so it loads at /
COPY --from=build /app/target/Restaurante.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080

CMD ["catalina.sh", "run"]
