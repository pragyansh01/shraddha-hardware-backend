FROM eclipse-temurin:17-jdk-alpine
VOLUME /tmp
COPY . .
RUN chmod +x mvnw && ./mvnw clean package -DskipTests
EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java -jar target/*.jar"]
