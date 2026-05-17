# Phishing Android

Aplicación Android compañera de `phishing_qt` para la escena de phishing del show **Bajo Ataque**. Muestra mensajes SMS simulados construidos desde la app Qt y reacciona al tap sobre un enlace falso.

## Qué es

La app se ejecuta en un tablet o teléfono llevado por una persona confederada en el público. Su pantalla se proyecta para toda la audiencia y forma parte de la narrativa escénica.

## Rol dentro del show

1. `phishing_qt` envía un mensaje de phishing.
2. La app lo muestra como un SMS simulado.
3. La persona en escena puede:
   - tocar el enlace falso
   - cerrar
   - eliminar
4. Si toca el enlace, la app muestra la pantalla de “Has sido hackeado” y envía una señal de vuelta a Qt.

## Pantallas

### Inbox

- fondo con estética Cuarzito
- paleta diferenciada respecto a `permission_android`
- mensaje estilo SMS
- enlace falso tocable
- botones `Cerrar` y `Eliminar`

### Has sido hackeado

- pantalla completa
- momento escénico de clímax
- se muestra solo tras tocar el enlace
- sin navegación hacia atrás

## Arquitectura y comunicación

- Aplicación Android nativa.
- Cliente WebSocket hacia `phishing_qt`.
- Conexión principal por ADB reverse a `localhost:8769`.
- Fallback por descubrimiento UDP.

Protocolo:

| Dirección | Evento | Mensaje |
|---|---|---|
| Qt -> Android | enviar mensaje | `{"type": "message", "body": "...", "link": "..."}` |
| Android -> Qt | enlace tocado | `{"type": "link_tapped"}` |

`Cerrar` y `Eliminar` no envían señal.

## Tecnología

| Capa | Tecnología |
|---|---|
| Plataforma | Android |
| Lenguaje | Kotlin |
| UI | Jetpack Compose |
| Min SDK | 26+ |
| Comunicación | WebSocket + fallback UDP |

## Estado actual

- Proyecto Android Studio creado.
- Cliente WebSocket implementado para el puerto `8769`.
- Fallback UDP previsto en `8770`.
- Inbox SMS implementado.
- Pantalla “Has sido hackeado” implementada.
- Tap sobre enlace conectado con señal hacia Qt.
- Prueba end-to-end con `phishing_qt` completada con éxito.
