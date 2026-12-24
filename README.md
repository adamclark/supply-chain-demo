# Supply Chain Demo

A small Spring Boot application for secure software supply-chain practices on OpenShift.

## Technology
- Java 17
- Spring Boot 2.7.9
- Maven
- JUnit 5

## Build and test
```bash
mvn clean verify
```

## Run locally
```bash
java -jar target/supply-chain-demo-1.0.0.jar
```

## Endpoints
| Endpoint | Description |
|---|---|
| `/` | Application name and version |
| `/health` | Application health |
| `/info` | Application and Java runtime information |
| `/actuator/health` | Spring Boot Actuator health |

## Build a container image
```bash
podman build -t supply-chain-demo:1.0.0 -f Containerfile .
```
