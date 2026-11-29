FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY target/nayika-beauty-store.jar app.jar

EXPOSE 8080

CMD ["java", "-jar", "app.jar"]
