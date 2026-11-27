# Guion del video (10 minutos)

Video de la entrega final. Aparecemos los tres: se graba en una videollamada (Meet o Zoom) con las cámaras prendidas y cada uno comparte pantalla en su bloque. Los tiempos suman 10:00; si un bloque se pasa, se recorta en la edición.

## Cómo se arma

- **Grabación:** videollamada grabada, cámaras en recuadro chico, 1080p. Probar el audio antes.
- **Demo:** se usan los clips grabados de antemano de `docs/video/` (sin voz) y se narra arriba. Así no hay esperas del GPS ni sorpresas del emulador. Si se prefiere en vivo, seguir los mismos pasos.
- **Edición:** CapCut o Clipchamp. Acelerar las esperas (GPS, envíos) y cortar los silencios.
- **Entrega:** YouTube oculto o Drive con "cualquiera con el link".
- **Regla:** no leer. Cada uno tiene las viñetas de su bloque y lo dice con sus palabras.

## Resumen

| Tiempo | Bloque | Quién | En pantalla |
| --- | --- | --- | --- |
| 0:00–0:45 | 1. Problema y propuesta | Tobías | Logo y las tres caras |
| 0:45–1:45 | 2. Diseño y experiencia | Matías | Figma |
| 1:45–3:15 | 3. Demo: iniciar un viaje | Matías | Clips 1 y 2 |
| 3:15–4:30 | 4. Demo: sensores y verificación | Lucas | Clips 3 y 4 |
| 4:30–6:45 | 5. Demo: offline, envíos y ganancias | Tobías | Clips 5, 6 y 7 |
| 6:45–9:00 | 6. Código y calidad | Los tres | Android Studio |
| 9:00–10:00 | 7. Devolución, límites, IA y cierre | Tobías, y cierran los tres | README |

## Bloque 1 · Problema y propuesta (0:00–0:45) · Tobías

En pantalla: el logo de Rodando y las tres cámaras.

- "Somos Tobías, Matías y Lucas, y esto es Rodando."
- Problema: muchos conductores del AMBA hacen los mismos recorridos todos los días y el auto no les deja nada. Las marcas quieren visibilidad en la calle, pero no saben si los autos circulan de verdad.
- Propuesta: el conductor lleva un vinilo con publicidad, registra cada viaje con foto y GPS desde la app, y cobra un fijo mensual más un monto por kilómetro.
- "La app tiene que funcionar donde maneja la gente: con mala señal. Por eso todo funciona sin conexión."

## Bloque 2 · Diseño y experiencia (0:45–1:45) · Matías

En pantalla: Figma, de los wireframes a la propuesta visual.

- Arrancamos con wireframes de baja fidelidad y llegamos a esta propuesta en Material 3.
- Tres pestañas: Inicio, Historial y Ganancias. Iniciar un viaje es la acción principal: botón grande, a mano del pulgar, porque se usa con el teléfono en un soporte.
- Cada pantalla tiene cinco estados: cargando, contenido, vacío, error y sin conexión.
- Accesibilidad: botones de al menos 48 dp que crecen con la letra, títulos que TalkBack anuncia como encabezados y avisos que lee solo.

## Bloque 3 · Demo: iniciar un viaje (1:45–3:15) · Matías

En pantalla: clip 1 (login e Inicio) y clip 2 (foto e inicio del viaje).

- Login de Lucía. Inicio muestra el saludo, la campaña de Pampa Bebidas, el vinilo y cuándo se sincronizó por última vez.
- "Iniciar viaje": la app pide los permisos en el momento en que hacen falta, no al abrir.
- Foto del vinilo: se encuadra, se revisa y la app dice "Vinilo verificado".
- Viaje en curso: tiempo, distancia y el mapa que va dibujando el recorrido. Hay una notificación fija: el viaje sigue aunque se bloquee el teléfono.
- Finalizar: foto final y pantalla de viaje guardado, con distancia y duración.

## Bloque 4 · Demo: sensores y verificación (3:15–4:30) · Lucas

En pantalla: clip 3 (el mapa durante el viaje) y clip 4 (3 intentos y reporte).

- GPS: Fused Location dentro de un servicio en primer plano. Descartamos posiciones con más de 50 m de error y saltos de más de 200 km/h, para no pagar kilómetros que no existieron.
- Verificación: ML Kit busca el código QR del vinilo en la foto, en el teléfono y sin conexión.
- Si no lo encuentra, se repite hasta 3 veces. Después el conductor puede seguir con el viaje "En revisión" o reportar el vinilo dañado, y el reporte le llega al equipo con la foto.
- "Reconocer el QR no prueba que el vinilo siguió puesto todo el viaje. Por eso el equipo aprueba cada viaje mirando las fotos."

## Bloque 5 · Demo: offline, envíos y ganancias (4:30–6:45) · Tobías

En pantalla: clip 5 (sin conexión), clip 6 (envíos parciales y aprobación) y clip 7 (Ganancias).

- Cortamos el servidor. Arriba aparece "Sin conexión", el viaje se guarda igual y en Historial queda "Sin enviar", esperando conexión.
- Levantamos el servidor y el viaje se envía solo: WorkManager lo manda aunque la app esté cerrada.
- Envíos parciales: simulamos que falla uno de cada dos. Llegan algunos, el resto queda reintentando y se envía después, sin duplicarse, porque cada viaje tiene un id generado en el teléfono.
- Página del equipo: vemos el viaje con sus fotos y lo aprobamos. En Historial pasa a "Aprobado".
- Ganancias: lo confirmado (viajes aprobados) y lo estimado (más los que esperan aprobación). Fijo de $50.000 entero con 12 días con viajes, más $50 por km hasta 1.500 km. Sin mínimo de km, para no incentivar vueltas de más.

## Bloque 6 · Código y calidad (6:45–9:00) · Los tres

En pantalla: Android Studio. Cada uno comparte su pantalla unos 45 segundos.

**Tobías (arquitectura y datos):** abrir `AppContainer.kt` y `ViajeRepositoryImpl.kt`.

- MVVM con capas de Clean Architecture: pantalla, ViewModel, caso de uso, repositorio y fuentes de datos (Room, API, sensores).
- Room es la fuente de verdad: las pantallas leen solo de Room y la red sincroniza por detrás.
- `sincronizarPendientes` sigue con el siguiente viaje aunque uno falle: eso permite los envíos parciales.

**Matías (pantallas):** abrir `UiState.kt` y `HistorialScreen.kt`.

- Cada ViewModel expone un `StateFlow` de `UiState` y la pantalla solo dibuja el estado.
- `collectAsStateWithLifecycle` deja de escuchar cuando la app pasa a segundo plano.
- Mostrar el estado del envío en Historial: enviando, esperando conexión o reintentando.

**Lucas (sensores y tests):** abrir `LimpiarRecorridoUseCase.kt` y correr `./gradlew test`.

- El dominio es Kotlin puro, sin Android: por eso se testea sin emulador.
- Más de 100 tests: ganancia, distancia, limpieza del recorrido, sincronización con envíos parciales y duplicados, y los ViewModels.
- Mostrar el resultado en verde.

## Bloque 7 · Devolución, límites, IA y cierre (9:00–10:00) · Tobías, y cierran los tres

En pantalla: README, sección de limitaciones.

- Por la devolución de la preentrega: separamos "enviado" de "aprobado", cada viaje guarda su tarifa, sacamos el mínimo de km y probamos pérdida de GPS, interrupciones y envíos parciales.
- Limitaciones: la API es simulada, la verificación no es una prueba total, y el alta del conductor y el cambio de vinilo quedaron diseñados pero no implementados.
- Uso de IA: usamos Claude como asistente para código y documentos, y lo declaramos en cada PR. Las decisiones de negocio y de alcance fueron nuestras, y probamos todo en el emulador.
- Cierre, cada uno una frase: qué aprendió o qué le sumaría a la próxima versión.

## Clips de la demo

Se graban antes, sin voz, en `docs/video/` (no se suben a git). Antes de grabar: API recién levantada sin `datos.json`, *Clear storage* de la app y la ruta GPX cargada.

| Clip | Qué se ve |
| --- | --- |
| 1 | Login de Lucía e Inicio |
| 2 | Iniciar viaje: permisos, foto con QR verificada, viaje en curso, finalizar con foto, viaje guardado |
| 3 | El mapa siguiendo la ruta GPX (se acelera en la edición) |
| 4 | Tres fotos sin QR, "Reportar vinilo dañado" y el reporte en la página del equipo |
| 5 | API cortada: aviso sin conexión, viaje "Sin enviar"; API de nuevo y el viaje se envía |
| 6 | "Falla uno de cada dos" con varios pendientes, Actualizar, aprobar en la página y "Aprobado" en Historial |
| 7 | Ganancias con lo confirmado y lo estimado |

## Checklist antes de grabar

- [ ] PR de la entrega final mergeado y la app corriendo desde `main`.
- [ ] Clips grabados y revisados.
- [ ] Figma abierto en la página "Rodando".
- [ ] Android Studio abierto con los archivos del bloque 6 en pestañas.
- [ ] `./gradlew test` corrido una vez antes, para que la segunda vez sea rápida.
- [ ] Un ensayo completo con cronómetro.
