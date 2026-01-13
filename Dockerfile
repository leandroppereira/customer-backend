# =========================
# Build stage
# =========================
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /workspace

COPY pom.xml .
RUN mvn -q -DskipTests dependency:go-offline

COPY src ./src
RUN mvn -q -DskipTests package

# =========================
# Runtime stage (Red Hat UBI)
# =========================
FROM registry.access.redhat.com/ubi9/openjdk-17-runtime

# Use um diretório padrão e gravável em imagens Java da Red Hat
WORKDIR /deployments

# Copia o Quarkus app (JVM)
COPY --from=build /workspace/target/quarkus-app/ /deployments/

EXPOSE 8080
ENV JAVA_OPTS=""
ENV STAGE="local"

CMD ["sh", "-c", "java $JAVA_OPTS -jar /deployments/quarkus-run.jar"]
