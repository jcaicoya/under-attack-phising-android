# NEXT_STEPS — Phishing Android

## Done
- [x] Create Android Studio project (Empty Activity, Kotlin, API 26+, Compose)
- [x] Create `.claude/CLAUDE.md` — project context
- [x] Create `.gitignore` — clean, no generated files
- [x] Create `NEXT_STEPS.md` — this file
- [x] Add WebSocket client (port 8769 via ADB tunnel, UDP fallback on 8770)
- [x] Build the Cuarzito background (cyan palette, distinct from `permissions-android`)
- [x] Build the SMS inbox screen (receive message from Qt, display SMS-style)
- [x] Build the "Has sido hackeado" screen (triggered by link tap)
- [x] Wire the protocol: link tap → send `link_tapped` signal to Qt
- [x] End-to-end connection test with `phishing_qt` — successful

## Pending

1. Add to Orchestrator (ADB launch, reverse tunnel port 8769, stop)
