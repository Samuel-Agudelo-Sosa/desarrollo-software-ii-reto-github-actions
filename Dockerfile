# Etapa 1: Compilación y pruebas con JDK 21
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

COPY gradlew .
COPY gradle gradle
COPY build.gradle.kts settings.gradle.kts ./
COPY src src

RUN chmod +x gradlew && ./gradlew clean test

# Etapa 2: Ejecución ligera con JRE 21
FROM eclipse-temurin:21-jre AS runtime
WORKDIR /app

COPY --from=build /app/build/classes/java/main ./classes

ENTRYPOINT ["java", "-cp", "classes", "CentroControl"]