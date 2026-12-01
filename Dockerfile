# Image d'execution du projet Spring Boot autoloc
# Le JAR est construit par l'etape "Build" du pipeline Jenkins (mvn package)
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
