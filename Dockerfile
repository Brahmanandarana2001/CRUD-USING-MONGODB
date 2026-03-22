FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY target/CRUD-USING-MONGODB-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8082

#Java jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
