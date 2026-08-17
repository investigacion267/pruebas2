FROM eclipse-temurin:11-jre-alpine

COPY target/*.jar service.jar.jar
RUN addgroup -g 1001 -S appuser && adduser -u 1001 -S appuser -g appuser
RUN chown -R appuser:appuser /opt/
RUN mkdir /opt/logs && chown -R appuser:appuser /opt/logs/
USER appuser
EXPOSE 8080

CMD java -XX:+UseContainerSupport -Dcom.sun.management.jmxremote ${JAVA_OPTS} -jar service.jar.jar