# NEXT_STEPS — Phising Android

## Done
- [x] Create Android Studio project (Empty Activity, Kotlin, API 26+, Compose)
- [x] Create `.claude/CLAUDE.md` — project context
- [x] Create `.gitignore` — clean, no generated files
- [x] Create `NEXT_STEPS.md` — this file

## Pending

1. Add WebSocket client (connect to `phising-qt` on port 8769 via ADB tunnel)
2. Build the Cuarzito background (palette distinct from `permissions-android`)
3. Build the SMS inbox screen (receive message from Qt, display SMS-style)
4. Build the "Has sido hackeado" screen (triggered by link tap)
5. Wire the protocol: link tap → send `link_tapped` signal to Qt
6. End-to-end test with `phising-qt`
7. Add to Orchestrator (ADB launch, reverse tunnel port 8769, stop)
