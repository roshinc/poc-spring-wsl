FROM icr.io/appcafe/websphere-liberty:25.0.0.9-full-java21-openj9-ubi-minimal

COPY --chown=1001:0 src/main/liberty/config/server.xml /config/server.xml
COPY --chown=1001:0 target/app.war /config/apps/app.war

RUN configure.sh
