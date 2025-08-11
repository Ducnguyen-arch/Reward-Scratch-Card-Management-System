
FROM openjdk:24 AS build

# Copy Maven wrapper & pom.xml trước (để cache dependency)
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# Tải dependency (cache)
RUN ./mvnw dependency:go-offline

COPY src src

#skip test
RUN ./mvnw clean package -DskipTests

FROM openjdk:24

# Copy file JAR từ stage build, đổi tên thành app.jar
COPY --from=build /target/*.jar app.jar

# Mở cổng 8080
EXPOSE 8080

# Chạy với profile docker
ENTRYPOINT ["java", "-jar", "app.jar", "--spring.profiles.active=docker"]

