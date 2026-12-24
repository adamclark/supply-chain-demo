FROM registry.access.redhat.com/ubi9/openjdk-17-runtime AS runtime

WORKDIR /app
COPY target/supply-chain-demo-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
