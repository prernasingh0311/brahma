FROM eclipse-temurin:17-jdk-alpine AS builder

WORKDIR /app

COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

COPY brahma-common/pom.xml brahma-common/
COPY brahma-web/pom.xml brahma-web/
COPY brahma-scheduler/pom.xml brahma-scheduler/
COPY brahma-consumer/pom.xml brahma-consumer/

RUN chmod +x mvnw && ./mvnw dependency:go-offline -B

COPY brahma-common/src brahma-common/src
COPY brahma-web/src brahma-web/src
COPY brahma-scheduler/src brahma-scheduler/src
COPY brahma-consumer/src brahma-consumer/src

RUN ./mvnw package -DskipTests -B -pl brahma-web -am

FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

RUN addgroup -S appgroup && adduser -S appuser -G appgroup

COPY --from=builder /app/brahma-web/target/*.jar app.jar

COPY configs/web/ /app/configs/

RUN chown -R appuser:appgroup /app

USER appuser

EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=3s --start-period=10s --retries=3 \
    CMD wget --no-verbose --tries=1 --spider http://localhost:8080/health || exit 1

ENV JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0 -XX:+UseG1GC"

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar --spring.config.location=file:/app/configs/application-${SPRING_PROFILES_ACTIVE:-dev}.yml"]
