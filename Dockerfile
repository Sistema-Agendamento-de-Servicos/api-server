FROM maven:3.9.9-eclipse-temurin-21 AS dev
RUN apt-get update && apt-get install -y --no-install-recommends rsync util-linux && rm -rf /var/lib/apt/lists/*
WORKDIR /app
COPY system.springboot/pom.xml ./pom.xml
COPY system.springboot/src ./src
COPY scripts /scripts
CMD ["sh", "/scripts/dev-start.sh"]
