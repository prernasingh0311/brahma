# Brahma - Spring Boot Service Template

Production-ready multi-module Spring Boot service template.

## Project Structure

```
brahma/
├── brahma-common/         # Shared utilities, models, repositories, DAOs
├── brahma-web/            # REST API controllers and services
├── brahma-scheduler/      # Scheduled background jobs
├── brahma-consumer/       # Kafka consumer module
├── configs/               # Environment-specific YAML configurations
│   ├── web/
│   ├── scheduler/
│   └── consumer/
└── pom.xml
```

## Modules

| Module | Description |
|--------|-------------|
| brahma-common | Constants, utilities, exceptions, models, entities, repositories, DAOs |
| brahma-web | REST controllers, services, filters, exception handlers |
| brahma-scheduler | Scheduled jobs and cron tasks |
| brahma-consumer | Kafka event listeners and processors |

## Build

```bash
./mvnw clean install
```

## Run

### Web Module

```bash
java -jar brahma-web/target/brahma-web-1.0.0.jar \
  --spring.config.location=configs/web/application-dev.yml
```

### Scheduler Module

```bash
java -jar brahma-scheduler/target/brahma-scheduler-1.0.0.jar \
  --spring.config.location=configs/scheduler/application-dev.yml
```

### Consumer Module

```bash
java -jar brahma-consumer/target/brahma-consumer-1.0.0.jar \
  --spring.config.location=configs/consumer/application-dev.yml
```

## Docker

```bash
docker-compose up -d
```

## API Endpoints

| Method | Path | Description |
|--------|------|-------------|
| GET | /health | Health check |
| POST | /example | Process example request |
| GET | /actuator/health | Spring Actuator health |
| GET | /swagger-ui.html | API documentation |

## Configuration

Environment-specific configurations are in the `configs/` directory:

- `application-dev.yml` - Development
- `application-stg.yml` - Staging
- `application-int.yml` - Integration
- `application-prd.yml` - Production

## Tech Stack

- Java 17
- Spring Boot 3.2.1
- Spring Data JPA
- Spring Kafka
- Swagger/OpenAPI
- H2/MySQL
- Docker

# improvements

metric and logging integration 
zookeeper integration : maintain dyn.yml for zookeeper nodes for dynamic configs