FROM eclipse-temurin:21-jdk AS build

WORKDIR /app

COPY . .

RUN chmod +x gradlew
RUN ./gradlew clean war --no-daemon

FROM tomcat:11.0-jre21-temurin

COPY --from=build \
    /app/build/libs/*.war \
    /usr/local/tomcat/webapps/currency-exchange.war