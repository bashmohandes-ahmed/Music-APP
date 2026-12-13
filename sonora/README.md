# SONORA — Music Streaming & Intelligence Platform

An advanced portfolio project demonstrating a responsive installable music app, Java/Spring Boot REST API, a standalone C++ playback-state engine, and Hadoop MapReduce listening analytics.

> **Scope honesty:** SONORA is a runnable engineering prototype. The C++ component implements playback state, queueing, seeking and volume logic; it is not an MP3/AAC decoder. The web client uses sample audio URLs and demo catalog data. Hadoop analytics is a separate batch job. This is not a production streaming service and does not include licensed music, DRM, payments, or real multi-region infrastructure.

## Architecture

```text
Desktop browser / Mobile browser (installable PWA)
                    |
              REST / JSON
                    |
          Java 17 + Spring Boot API
             |              |
        H2 database      Listening events
                            |
                       JSONL export
                            |
                    Hadoop MapReduce job

C++ Playback Core (standalone library + CLI demo)
  - queue / play / pause / next / previous / seek / volume
```

## Requirements

- Java 17+
- Maven 3.9+
- CMake 3.20+
- C++17 compiler (GCC, Clang or MSVC)
- Optional: Hadoop 3.x for the analytics job

## Run the backend

```bash
cd backend
mvn spring-boot:run
```

API base URL: `http://localhost:8080`

Useful endpoints:
- `GET /api/health`
- `GET /api/songs`
- `GET /api/songs/{id}`
- `GET /api/playlists`
- `POST /api/playlists`
- `POST /api/playlists/{id}/songs/{songId}`
- `POST /api/events/listen`
- `GET /api/analytics/summary`

The H2 database is in-memory by default. H2 console: `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:sonora`, user `sa`, blank password).

## Run the app (desktop + mobile)

Serve the `client` folder from any static HTTP server. For example:

```bash
cd client
python -m http.server 4173
```

Open `http://localhost:4173`. The layout adapts to desktop and mobile. The service worker and manifest make it installable as a PWA when served from localhost or HTTPS.

The client expects the API at `http://localhost:8080`. If you host the client elsewhere, update `API_BASE` in `client/app.js`. If your browser blocks cross-origin requests, use the included local setup or configure the backend CORS allow-list.

## Build and test C++ engine

```bash
cd cpp-engine
cmake -S . -B build
cmake --build build
ctest --test-dir build --output-on-failure
./build/sonora_demo
```

On Windows, run `build\\Debug\\sonora_demo.exe` or `build\\Release\\sonora_demo.exe` depending on the generator.

## Run Hadoop analytics (optional)

The analytics job is a separate Maven project:

```bash
cd analytics-hadoop
mvn clean package
hadoop jar target/sonora-hadoop-analytics-1.0.0.jar com.sonora.analytics.TopSongsJob \
  input/listening-events.jsonl output/top-songs
```

Input format: one JSON object per line:
`{"songId":"s1","songTitle":"Midnight City","userId":"u1","playedAt":"2026-12-13T10:00:00Z","durationSeconds":180}`

The MapReduce job uses a deliberately small, dependency-free JSON field extractor for this fixed event schema. For production, replace it with a schema-aware parser and validate malformed records.

## Tests

```bash
cd backend && mvn test
cd ../cpp-engine && cmake -S . -B build && cmake --build build && ctest --test-dir build
```

## Agile delivery artifacts

See:
- `agile/PRODUCT_BACKLOG.md`
- `agile/SPRINT_PLAN.md`
- `agile/USER_STORIES.md`
- `docs/ARCHITECTURE.md`
- `docs/TEST_STRATEGY.md`

## Engineering roadmap

1. Replace sample catalog with licensed catalog ingestion.
2. Add PostgreSQL, migrations, authentication, refresh tokens and role-based authorization.
3. Add real audio decoding/output via a vetted audio library (e.g. miniaudio) and platform audio backends.
4. Add event streaming (Kafka) and schema registry before large-scale analytics.
5. Add Hadoop data validation, partitioning, data-quality checks and scheduled jobs.
6. Add observability (OpenTelemetry, metrics, traces, structured logs), load tests and deployment automation.
7. Wrap the PWA with Capacitor/Tauri or build native clients if the target role requires native iOS/macOS engineering.

## Portfolio demo script

1. Open the app on desktop and mobile viewport.
2. Search the catalog and add a track to a playlist.
3. Play a track and send a listening event.
4. Open analytics summary and inspect event counts.
5. Run the C++ engine tests and demo.
6. Run the Hadoop job against a JSONL export and inspect the top-song output.
7. Explain trade-offs: PWA vs native, state engine vs codec, online API vs batch analytics, and H2 vs production database.
