# ══════════════════════════════════════════════
# Stage 1 — BUILD
# ══════════════════════════════════════════════
FROM maven:3.9-eclipse-temurin-21-alpine AS build

WORKDIR /app

# Copie des fichiers POM pour profiter du cache Docker
COPY pom.xml ./pom.xml
COPY rest-api-competition/pom.xml ./rest-api-competition/pom.xml
COPY server-competition/pom.xml ./server-competition/pom.xml

# Téléchargement des dépendances (en cache tant que les POM ne changent pas)
RUN mvn dependency:go-offline -q

# Copie du code source
COPY rest-api-competition/src ./rest-api-competition/src
COPY server-competition/src ./server-competition/src

# Construction de l'application
RUN mvn clean package -DskipTests -q

# ══════════════════════════════════════════════
# Stage 2 — RUNTIME
# ══════════════════════════════════════════════
FROM eclipse-temurin:21-jre-alpine AS runtime

WORKDIR /app

LABEL maintainer="fello.miage" \
      service="competition-service" \
      version="0.0.1-SNAPSHOT"

# Installation de curl (utilisé par le healthcheck Docker) + utilisateur non-root
RUN apk add --no-cache curl && \
    addgroup -S odoru && \
    adduser -S odoru -G odoru && \
    mkdir -p /app/config && \
    chown -R odoru:odoru /app

COPY --from=build --chown=odoru:odoru /app/server-competition/target/*.jar app.jar

# Exposition du port
EXPOSE 8080

# Utilisateur non-root
USER odoru

# Configuration JVM optimisée pour les conteneurs
ENTRYPOINT ["java", \
            "-XX:+UseContainerSupport", \
            "-XX:MaxRAMPercentage=75.0", \
            "-XX:+ExitOnOutOfMemoryError", \
            "-Djava.security.egd=file:/dev/./urandom", \
            "-Dspring.cloud.config.import-check.enabled=false", \
            "-jar", \
            "app.jar"]
