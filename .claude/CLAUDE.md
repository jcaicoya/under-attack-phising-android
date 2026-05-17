# CLAUDE.md — Phishing Android

Instrucciones de trabajo específicas para este subproyecto.

## Lectura obligatoria al empezar

Antes de trabajar aquí, lee y aplica también:

- `README.md`
- `RUNBOOK.md`
- `NEXT_STEPS.md`

## Qué contiene cada archivo

- `README.md`: qué es la app, rol en show, pantallas, arquitectura y estado.
- `RUNBOOK.md`: deploy, arranque, conexión y manejo.
- `NEXT_STEPS.md`: pasos hechos y pendientes.
- `.claude/CLAUDE.md`: reglas de trabajo específicas de este directorio.

No dupliques información entre estos archivos. Cada dato debe vivir en un único sitio.

## Forma de trabajar en este directorio

- El usuario se encarga de compilar, instalar, probar, hacer commits y hacer push.
- Si cambias flujo escénico, protocolo, conexión o backlog, actualiza el archivo correspondiente.
- Si cambias el protocolo Qt/Android, mantén sincronizados `phishing_qt` y `phishing_android`.
- Tras cada commit, `README.md`, `RUNBOOK.md` y `NEXT_STEPS.md` deben seguir reflejando el estado real del proyecto.

## Reglas funcionales de esta app

- Todo el texto visible debe estar en español.
- `Cerrar` y `Eliminar` son acciones silenciosas.
- El tap en el enlace envía `link_tapped`.
- No debe haber UI de configuración; la app siempre está en modo show.

## Alcance de este archivo

Este archivo no debe repetir documentación general de la app ni instrucciones operativas de uso; eso pertenece a `README.md` o `RUNBOOK.md`.
