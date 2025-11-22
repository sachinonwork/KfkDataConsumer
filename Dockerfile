FROM techiescamp/jre-17:1.0.0
WORKDIR /app
COPY ./target/DataConsumerKfK-1.0-SNAPSHOT.jar /app
EXPOSE 8080
CMD ["java", "-jar", "DataConsumerKfK-1.0-SNAPSHOT.jar"]