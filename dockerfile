FROM openjdk:21-jdk-slim
RUN addgroup --system template-group && adduser --system --ingroup template-group template-user
USER template-user:template-group
COPY target/hexagonal-architecture-base*.jar hexagonal-architecture-base.jar
ENTRYPOINT ["java","-jar","/hexagonal-architecture-base.jar"]