# Music-APP (SONORA prototype)

A portfolio prototype of a music app, kept in the [`sonora/`](sonora/) folder:
a responsive PWA client, a Java 17 / Spring Boot REST API, a standalone C++17
playback-state engine, and a Hadoop MapReduce listening-analytics job.

> **Scope — read this first:** this is a runnable engineering demo, not a
> production streaming service. The catalog, artwork and listening events are
> **sample/demo data**; there is no licensed music, DRM, payments, or user
> authentication. The C++ component models playback state (queue, play/pause,
> seek, volume) — it is not an audio decoder. The database is in-memory H2 by
> default and resets on restart.

> **Relationship to SONORA-Music-App:** this repository holds the earlier
> snapshot of the project. The extended version (event types, PostgreSQL
> profile, PowerShell build scripts, expanded analytics) lives in
> [SONORA-Music-App](https://github.com/bashmohandes-ahmed/SONORA-Music-App).

## Layout

| Path | What it is |
|---|---|
| `sonora/client/` | HTML/CSS/JS PWA (desktop + mobile, installable) |
| `sonora/backend/` | Spring Boot API (`/api/health`, `/api/songs`, `/api/playlists`, `/api/events/listen`, `/api/analytics/summary`) |
| `sonora/cpp-engine/` | C++17 playback-state library, CLI demo, CTest tests |
| `sonora/analytics-hadoop/` | MapReduce top-songs job over a JSONL fixture |
| `sonora/agile/`, `sonora/docs/` | Backlog, user stories, architecture, test strategy |

## Run it

Prerequisites: JDK 17+, Maven 3.9+, CMake 3.20+ and a C++17 compiler
(Hadoop 3.x only for the optional analytics job).

```bash
# Backend API on http://localhost:8080
cd sonora/backend && mvn spring-boot:run

# Client on http://localhost:4173 (separate terminal)
cd sonora/client && python3 -m http.server 4173

# C++ engine tests + demo
cd sonora/cpp-engine && cmake -S . -B build && cmake --build build
ctest --test-dir build --output-on-failure
```

Full details, endpoint list and the Hadoop job are documented in
[`sonora/README.md`](sonora/README.md).

## Tests

```bash
cd sonora/backend && mvn test          # MockMvc API integration tests
cd sonora/cpp-engine && ctest --test-dir build --output-on-failure
```

## License

MIT — see [`LICENSE`](LICENSE). Sample catalog data is for demonstration only.
