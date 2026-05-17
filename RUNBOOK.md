# Phishing Android Runbook

## Deploy

### Build local

1. Abrir este directorio en Android Studio.
2. Sincronizar Gradle.
3. Compilar e instalar en el dispositivo Android de show.

## Arranque y conexión

- La app funciona como cliente WebSocket.
- Puerto principal: `8769`.
- Flujo preferente: ADB reverse `tcp:8769 -> tcp:8769`.
- Endpoint principal: `ws://localhost:8769`.
- Fallback: descubrimiento UDP y conexión alternativa si no hay túnel ADB.

## Manejo de la aplicación

### Pantalla de inbox

- la app muestra el mensaje recibido desde Qt
- el enlace falso es tocable
- `Cerrar` no envía señal
- `Eliminar` no envía señal

### Pantalla de hackeado

- aparece tras tocar el enlace
- envía `link_tapped` a Qt
- no debe permitir volver atrás durante el momento escénico

## Flujo operativo de show

1. Preparar el dispositivo Android.
2. Asegurar el túnel ADB reverse o la conectividad alternativa.
3. Lanzar la app antes de la escena o desde orchestrator cuando esté integrado.
4. Desde `phishing_qt`, enviar las distintas versiones del mensaje.
5. La persona en escena interactúa con el mensaje según el guion.

## Consideraciones operativas

- La app no tiene UI de configuración; siempre está en modo show.
- Todo el texto visible debe estar en español.
- La estética debe mantenerse distinta de `permission_android`.
- La integración con orchestrator sigue pendiente.
