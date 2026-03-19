FROM icr.io/appcafe/websphere-liberty:25.0.0.9-full-java21-openj9-ubi-minimal

ENV TZ="America/New_York"

# Copy Liberty config
COPY --chown=1001:0 src/main/liberty/config/ /config/

# Copy built WAR
COPY --chown=1001:0 target/*.war /config/apps/

RUN configure.sh
