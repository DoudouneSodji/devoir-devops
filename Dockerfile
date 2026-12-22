# Dockerfile du devoir : il contient volontairement plusieurs erreurs et mauvaises pratiques.
FROM maven:latest AS build
WORKDIR /app
COPY . .
RUN mvn -B -q dependency:go-offline
RUN mvn -B -q package -DskipTests

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/target/app.jar app.jar
EXPOSE 80
ENTRYPOINT ["java", "-jar", "app.jar"]
