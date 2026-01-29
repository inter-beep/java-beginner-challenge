# Build stage
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY src ./src
RUN mkdir -p out \
 && javac -encoding UTF-8 -d out $(find src/main/java -name "*.java")

# Runtime stage
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/out ./out
COPY input ./input
# default command is overridden by docker-compose
CMD ["java", "-cp", "/app/out", "de.inter.interview.Main", "/app/input/policies.txt"]
