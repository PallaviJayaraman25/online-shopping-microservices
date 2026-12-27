FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app
COPY . .
RUN chmod +x ./mvnw 2>/dev/null || true
RUN if [ -f ./mvnw ]; then ./mvnw -B clean package -DskipTests; else mvn -B clean package -DskipTests; fi

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]