# --- build stage ---
FROM eclipse-temurin:21-jdk AS build
WORKDIR /src
COPY . .
RUN mkdir -p out \
 && javac -d out app/AppConfig.java app/Main.java

# --- run stage ---
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /src/out /app/out
EXPOSE 8080
ENV PORT=8080
CMD ["java", "-cp", "/app/out", "lab.Main"]
