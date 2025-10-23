# Build stage
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY . .
RUN ./mvnw -q -DskipTests clean package

# Runtime stage
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*-SNAPSHOT.jar /app/app.jar
EXPOSE 8080
# Env passed at runtime for DB and port
ENV SPRING_DATASOURCE_URL="jdbc:sqlserver://host.docker.internal:1433;databaseName=InventoryPro;encrypt=true;trustServerCertificate=true"
ENV SPRING_DATASOURCE_USERNAME=sa
ENV SPRING_DATASOURCE_PASSWORD=YourStrong!Passw0rd
ENV SERVER_PORT=8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
