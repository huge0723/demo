# 1단계: Gradle 빌드
FROM eclipse-temurin:27-jdk AS build

WORKDIR /app

COPY . .

RUN chmod +x gradlew
RUN ./gradlew clean bootJar -x test

# 2단계: Spring Boot 실행
FROM eclipse-temurin:27-jre

WORKDIR /app

COPY --from=build /app/build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]