FROM eclipse-temurin:21-jre

WORKDIR /opt/app

ARG APP_VERSION

COPY build/libs/volunteer-service-${APP_VERSION}.jar app.jar

EXPOSE 9090

CMD ["java", "-jar", "app.jar"]