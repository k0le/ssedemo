# Server-Sent Events (SSE) Demo

A minimal Spring Boot application demonstrating Server‑Sent Events (SSE) using SseEmitter. It lets clients subscribe to a stream and receive messages pushed from the server.

## Features
- Subscribe to a live SSE stream
- Broadcast messages to all connected clients
- Simple REST API (no database)

## Tech Stack
- Java (Spring Boot)
- Spring Web (SseEmitter)
- Maven

## Requirements
- Java 25 (as configured in pom.xml via the <java.version> property)

Note: If you need an LTS JDK, change <java.version> in pom.xml to 17 or 21 and rebuild.

## How it works (high level)
- Clients open a long‑lived HTTP connection to receive events: GET /api/data/subscribe
- Any POST to /api/data with a text body is sent to all currently connected clients

## Run the app
- With Maven (recommended during development):
  - ./mvnw spring-boot:run
- Or build a jar and run:
  - ./mvnw -DskipTests package
  - java -jar target/ssedemo-*.jar

By default the app runs on http://localhost:8080

## API
- Subscribe to SSE stream
  - GET /api/data/subscribe
  - Response: text/event-stream (keeps the connection open)
- Send a message to all subscribers
  - POST /api/data
  - Headers: Content-Type: text/plain
  - Body: raw text (the message)

### cURL examples
- Start a subscriber (will keep running and print messages):
  - curl -N http://localhost:8080/api/data/subscribe
- Send a message:
  - curl -X POST http://localhost:8080/api/data \
    -H "Content-Type: text/plain" \
    --data "Hello from the server!"

## Notes
- Connections are stored in memory; restarting the app will disconnect clients.
- This demo intentionally omits authentication and persistence for simplicity.

Last updated: 2025-10-18