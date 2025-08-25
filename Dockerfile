FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY . /app
RUN ./mvnw -q -DskipTests package || true
CMD ["java","-jar","target/banco-0.0.1-SNAPSHOT.jar"]
