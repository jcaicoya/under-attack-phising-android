# CLAUDE.md — Phising Android

Working context for Claude or another coding agent modifying the Phising Android companion app.

## Purpose

Android companion to `phising-qt`. Displays simulated incoming SMS messages built by the Qt operator app during the phishing scene of the Bajo Ataque cybershow.

The app runs on a tablet carried by a planted confederate in the audience. It is projected for the full audience via a connected projector.

## Role in the Show

1. Qt sends a phishing message (text + fake link) via WebSocket.
2. The app displays it as a simulated SMS in an inbox.
3. The confederate has three choices:
   - **Tap the fake link** → shows a full-screen "has sido hackeado" screen + sends a signal back to Qt → Qt triggers its climax screen (screen 5).
   - **Cerrar** → silent, no signal sent (simulates ignoring the message).
   - **Eliminar** → silent, no signal sent (simulates deleting the message).
4. Each of the four builder screens in Qt can send a new version of the message; the inbox receives and displays each one.

## Connection Architecture

- WebSocket **client** — connects to `phising-qt`'s WebSocket server.
- Port: **8769** (ADB reverse tunnel: `adb reverse tcp:8769 tcp:8769`).
- Primary: `ws://localhost:8769`
- Fallback: UDP discovery (consistent with other pairs in the suite).
- Tunnel and app launch managed by Orchestrator via ADB before the show starts.

## Screen Spec

### Inbox screen
- Background: Cuarzito character, color palette distinct from `permissions-android`.
- Simulated SMS-style incoming message panel.
- Fake tappable link inside the message body.
- Two action buttons: **Cerrar** / **Eliminar** (both silent — no signal sent).
- Tapping the link triggers the hacked screen and sends signal to Qt.

### "Has sido hackeado" screen
- Full-screen, spectacular, theatrical.
- Consequence hinted, not shown (no fake login page).
- Appears only after link tap. No back navigation — this is the show's climax moment.

## Qt ↔ Android Protocol

| Direction | Event | Message |
|---|---|---|
| Qt → Android | Send phishing message | `{"type": "message", "body": "...", "link": "..."}` |
| Android → Qt | Link tapped | `{"type": "link_tapped"}` |

Close and Delete send nothing.

## Implementation Rules

1. All UI text in Spanish.
2. WebSocket protocol consistent with other Android companions in the suite.
3. Close and Delete are silent — no signal, no Qt state change.
4. Background and visual style: Cuarzito aesthetic, palette distinct from `permissions-android`.
5. No configuration UI — the app is always in show mode.

## Current State

Fresh Android Studio project. Empty Activity, Kotlin, API 26+, Jetpack Compose.
Package: `com.cuarzopolar.phising`. No show logic implemented yet.

## Validation Expectations

The user is responsible for building, installing, and running on device.
Stop after each code change with a note that it is ready for the user's build/test pass.
Do not run or install the app unless explicitly asked.
