FROM eclipse-temurin:21-jre

WORKDIR /opt/app

COPY build/libs/volunteer-service-1.0-SNAPSHOT.jar app.jar

EXPOSE 9090

CMD ["java", "-jar", "app.jar"]