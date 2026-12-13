# Test Strategy

## Java
- Unit tests for playlist rules and analytics aggregation.
- Spring Boot integration test for health and catalog endpoints.
- Future: Testcontainers with PostgreSQL, API contract tests, authorization tests.

## C++
- Deterministic unit tests for play/pause, next/previous, seek bounds and volume bounds.
- Future: fuzz queue inputs, sanitizers, thread-safety tests and audio-device integration tests.

## Client
- Manual responsive checks at mobile and desktop widths.
- Future: Playwright end-to-end tests for search, playlist creation and event submission.

## Hadoop
- Local-mode integration test with a tiny JSONL fixture.
- Future: malformed-row counters, schema validation, skew tests and cluster-scale benchmarks.
