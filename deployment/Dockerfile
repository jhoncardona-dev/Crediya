FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /workspace
COPY . .
RUN chmod +x ./gradlew && ./gradlew :app-service:bootJar --no-daemon

FROM eclipse-temurin:21-jre-alpine AS runtime
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
WORKDIR /app
COPY --from=build --chown=appuser:appgroup \
    /workspace/applications/app-service/build/libs/crediya-autenticacion-ms.jar \
    /app/crediya-autenticacion-ms.jar
ENV JAVA_OPTS="-XX:MaxRAMPercentage=70 -XX:+ExitOnOutOfMemoryError -Djava.security.egd=file:/dev/./urandom"
EXPOSE 8080
USER appuser
ENTRYPOINT ["/bin/sh", "-c", "exec java $JAVA_OPTS -jar /app/crediya-autenticacion-ms.jar"]
