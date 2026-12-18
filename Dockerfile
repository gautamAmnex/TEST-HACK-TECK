FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /src
COPY pom.xml .
COPY src src
RUN mvn -B -q package -DskipTests

FROM eclipse-temurin:latest
WORKDIR /app
ADD target/lib lib
COPY --from=build /src/target/bookstore.jar .
EXPOSE 8080
CMD ["java", "-cp", "bookstore.jar:lib/*", "com.example.bookstore.BookStoreApp"]
