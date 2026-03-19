# AGENTS.md

## Goal
Generate a minimal Proof-of-Concept Spring Boot WAR application that runs on IBM WebSphere Liberty locally and in Docker.

## Requirements

### Tech Stack
- Java 21
- Maven
- Spring Boot (WAR packaging)
- IBM WebSphere Liberty runtime (wlp-jakartaee10 25.0.0.9)

### Project Structure
- Packaging: WAR
- Final artifact: target/app.war

### Maven Setup

Include:
- spring-boot-starter-web
- provided scope for servlet container

Add plugin:

io.openliberty.tools:liberty-maven-plugin:3.11.5

Configuration:
- embedded = false
- runtimeArtifact:
    com.ibm.websphere.appserver.runtime:wlp-jakartaee10:25.0.0.9:zip

### Liberty Config

Create:
src/main/liberty/config/server.xml

Minimal config:
- featureManager with:
    - jakartaee-10.0
- httpEndpoint on port 9080
- application deployment:
    location="app.war"

### Spring Boot App

- Simple @SpringBootApplication
- One REST endpoint:
    GET /hello -> "Hello from Liberty + Spring Boot"

### Build

Command:
mvn clean package

### Local Run (Liberty)

Use:
mvn liberty:run

App should be accessible at:
http://localhost:9080/hello

### Docker

Create Dockerfile using:

FROM icr.io/appcafe/websphere-liberty:25.0.0.9-full-java21-openj9-ubi-minimal

Steps:
- copy server config to /config
- copy WAR to /config/apps
- run configure.sh

### Docker Run

Build:
docker build -t liberty-poc .

Run:
docker run -p 9080:9080 liberty-poc

Test:
http://localhost:9080/hello
