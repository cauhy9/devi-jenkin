FROM openjdk:17-jdk-slim
EXPOSE 9096
ADD target/jenkinDemo-0.0.1-SNAPSHOT.jar jenkinDemo-0.0.1-SNAPSHOT.jar
ENTRYPOINT [ "java","-jar","jenkinDemo-0.0.1-SNAPSHOT.jar" ]