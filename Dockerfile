# syntax=docker/dockerfile:1

# ---------- Build stage ----------
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

# Leverage Maven Wrapper for consistent builds
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN ./mvnw -q -ntp -B -DskipTests dependency:go-offline

# Copy sources and build
COPY src ./src
RUN ./mvnw -q -ntp -B -DskipTests package

# ---------- Runtime stage ----------
FROM eclipse-temurin:21-jre
WORKDIR /app

ENV JAVA_OPTS="-XX:MaxRAMPercentage=75"
# Default DB envs (override in docker run or compose)
ENV DB_URL="jdbc:sqlserver://sqlserver:1433;databaseName=InventoryDB;encrypt=true;trustServerCertificate=true"
ENV DB_USERNAME=sa
ENV DB_PASSWORD=YourStrong!Passw0rd

EXPOSE 8080
COPY --from=build /app/target/inventory-0.0.1-SNAPSHOT.jar /app/app.jar
ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar /app/app.jar"]
