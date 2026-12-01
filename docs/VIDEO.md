# Video de la entrega final: guion y paso a paso

Video de 10 minutos como máximo. Este documento tiene todo lo necesario para hacerlo sin conocer la app.

> **Cómo quedó al final:** los clips de la demo se grabaron siguiendo las secciones 1 a 4, y en lugar de la videollamada con cámaras cada uno grabó su narración por separado con el guion de [`VOCES.md`](VOCES.md). La narración se sincronizó con lo que se ve en pantalla y se sumó música de fondo. Las secciones 5 y 6 quedan como referencia.

1. [Preparar la compu](#1-preparar-la-compu-una-sola-vez) (una sola vez)
2. [Antes de cada grabación](#2-antes-de-cada-grabación)
3. [Cómo grabar los clips](#3-cómo-grabar-los-clips)
4. [Los clips de la demo, paso a paso](#4-los-clips-de-la-demo-paso-a-paso)
5. [La videollamada y el guion de cada uno](#5-la-videollamada-y-el-guion-de-cada-uno)
6. [Edición y entrega](#6-edición-y-entrega)

**Cómo lo armamos:** primero alguien graba la demo de la app en clips cortos, sin voz (sugerido: Matías). Después hacemos una videollamada grabada con las tres cámaras, donde cada uno narra su parte arriba de los clips y muestra código. Al final se edita y se sube.

---

## 1. Preparar la compu (una sola vez)

### 1.1 Bajar el proyecto

1. Abrir Android Studio.
2. Si ya tenían el proyecto: abrirlo y, arriba a la izquierda, en el nombre de la rama, elegir `main` y después *Git → Pull*.
3. Si no lo tenían: en la pantalla de bienvenida, *Clone Repository* (o *File → New → Project from Version Control*), pegar `https://github.com/Tobiasjuarez/Rodando.git` y *Clone*.
4. Esperar a que termine el *Gradle Sync* (barra de progreso abajo a la derecha). La primera vez tarda varios minutos.

### 1.2 Instalar Node (para la API simulada)

La "API simulada" es un programa chico (`api-mock/server.js`) que hace de servidor de la empresa en tu compu: recibe los viajes de la app y tiene una página para aprobarlos.

1. Bajar Node desde <https://nodejs.org> (botón **LTS**) e instalarlo con las opciones por defecto.
2. Para comprobar: abrir una terminal y escribir `node -v`. Tiene que mostrar un número de versión, por ejemplo `v22.x.x`.
   - **Windows:** tecla Windows, escribir `cmd` y abrir *Símbolo del sistema*.
   - **Mac:** abrir la app *Terminal*.

### 1.3 Tener un emulador

1. En Android Studio, *Device Manager* (ícono de teléfono en la barra derecha).
2. Si no hay ninguno: **+** → *Create Virtual Device* → *Pixel 9 Pro* (o cualquier Pixel) → la imagen de Android más nueva → *Finish*.
3. Tocar ▶ al lado del emulador para prenderlo. Aparece en la ventana *Running Devices*.

---

## 2. Antes de cada grabación

### 2.1 Levantar la API

1. Abrir una terminal dentro de la carpeta `api-mock` del proyecto:
   - **Windows:** en el Explorador, entrar a `Rodando\api-mock`, escribir `cmd` en la barra de direcciones y Enter.
   - **Mac o Android Studio:** en la pestaña *Terminal* de abajo, escribir `cd api-mock`.
2. Para arrancar de cero, borrar el archivo `datos.json` y la carpeta `fotos` si existen (se crean solos).
3. Escribir `node server.js` y Enter. Tiene que decir "API simulada de Rodando en http://localhost:3000".
4. **Windows:** si aparece un aviso del Firewall, tocar *Permitir acceso*.
5. **No cerrar esa terminal** mientras se graba. Para apagar la API: `Ctrl + C` en esa terminal.

### 2.2 Abrir la página del equipo

En el navegador de la compu, entrar a <http://localhost:3000>. Ahí se ven los viajes que llegan, con sus fotos, y se aprueban o rechazan.

### 2.3 Correr la app

1. Con el emulador prendido, tocar ▶ **Run 'app'** arriba en Android Studio (o *Run → Run 'app'*).
2. La app se instala y se abre sola en el emulador.

Si el emulador no tiene internet (la app muestra "Sin conexión" arriba): *Device Manager* → **⋮** al lado del emulador → *Cold Boot Now*.

### 2.4 Cosas del emulador que hay que saber

- **Tocar:** un clic. **Mantener apretado:** apretar el botón del mouse y sostenerlo un segundo.
- **Controles extendidos:** en *Running Devices*, el botón **⋮** de la barra del emulador abre *Extended controls* (ubicación, cámara, grabación).
- **Panel rápido de Android** (para el modo avión): arrastrar con el mouse desde arriba de la pantalla del emulador hacia abajo, dos veces.

---

## 3. Cómo grabar los clips

Se graba la pantalla del emulador con el grabador de Android Studio. No hace falta instalar nada.

1. En la barra de *Running Devices*, tocar el botón **Screen Record** (círculo rojo). Si el emulador está en una ventana aparte: **⋮** → *Record and Playback* → *Start Recording*.
2. Hacer los pasos del clip.
3. Tocar el mismo botón para parar y guardar el video en `docs/video/` con el nombre del clip (`clip-1`, `clip-2`…). Esa carpeta no se sube a git.

**Consejos:**

- Cada clip, menos de 3 minutos. Si hay que esperar (el GPS, un envío), cortar la grabación y seguir con otra; después se unen.
- Moverse despacio y dejar 2 segundos quieto en cada pantalla importante, así se puede narrar arriba.
- Si algo sale mal, se repite el clip. Nadie ve los intentos.

**Grabar la página del equipo** (clips 4 y 6): es una página del navegador, así que se graba con la compu:

- **Windows:** `Windows + Alt + R` graba la ventana activa (Xbox Game Bar). Otra opción: *Recortes* → *Grabar*.
- **Mac:** `Cmd + Shift + 5` → *Grabar parte de la pantalla*.

---

## 4. Los clips de la demo, paso a paso

Hacerlos en este orden: cada uno deja la app lista para el siguiente.

### Clip 1 · Login e Inicio

1. Empezar a grabar con la app en la pantalla de login ("Rodando" con los campos Email y Contraseña).
2. Tocar **Email** y escribir `lucia@rodando.com.ar`.
3. Tocar **Contraseña** y escribir `rodando123`.
4. Tocar **Ingresar**.
5. Si Android pregunta por los dispositivos de la red local, tocar **Permitir**. (Si no se permite, la app no llega a la API.)
6. Aparece **Inicio**. Quedarse unos segundos para que se vea:
   - "Hola, Lucía" y debajo cuándo se sincronizó;
   - la tarjeta verde **CAMPAÑA ACTIVA · Pampa Bebidas**;
   - el **Vinilo Parcial** ($50.000/mes + $50/km);
   - el resumen del mes (ganancia, días con viajes, km pagos).
7. Parar la grabación.

### Clip 2 · Iniciar y finalizar un viaje con la foto verificada

**Preparar antes de grabar:** *Extended controls* (**⋮**) → **Location** → *Single points* → **Load GPX/KML** → elegir `docs/emulador/ruta-corta-ramos-mejia-liniers.gpx`. No darle Play todavía. En *Playback speed* elegir **4x**.

**Parte A · inicio (grabar):**

1. En Inicio, tocar **Iniciar viaje**.
2. La primera vez, Android pide permisos:
   - ubicación: **Mientras se usa la app**;
   - notificaciones: **Permitir**.
3. Se abre **Foto del vinilo**. Si pide la cámara: **Mientras se usa la app**.
4. **Mantener apretado** el botón **Sacar foto** un segundo. Es el modo prueba: usa una foto con el código QR del vinilo en vez de la cámara.
5. Aparece "Buscando el código del vinilo…" y después **Vinilo verificado**.
6. Tocar **Usar foto e iniciar**.
7. Aparece **Viaje en curso** con TIEMPO, DISTANCIA y el mapa. Parar la grabación.

**Parte B · el auto se mueve (grabar):**

1. En *Extended controls → Location*, tocar ▶ (**Play route**). Volver a la ventana del emulador.
2. Grabar unos 30 segundos: la distancia sube y el mapa dibuja el recorrido.
3. Mostrar la notificación fija: arrastrar desde arriba de la pantalla hacia abajo. Dice "Viaje en curso · Registrando tu recorrido". Volver a subirla.
4. Parar la grabación y dejar que la ruta siga hasta que la distancia pase de 1 km (unos 2 minutos a 4x).

**Parte C · fin (grabar):**

1. Tocar **Finalizar viaje** y en la pregunta tocar **Finalizar**.
2. Se abre **Foto final del vinilo**. **Mantener apretado** **Sacar foto** → **Vinilo verificado** → **Usar foto y finalizar**.
3. Aparece el viaje guardado con distancia, duración y suma por km. Quedarse unos segundos.
4. Tocar **Ver detalle del viaje**: mapa del recorrido, las dos fotos, tarifa y estado ("Por aprobar").
5. Parar la grabación. En *Extended controls → Location*, parar la ruta (■).

### Clip 3 · El mapa durante el viaje

Es la parte B del clip 2. Si quedó corta, grabar otro viaje igual, solo la parte del mapa.

### Clip 4 · Tres fotos sin QR y reporte de vinilo dañado

1. En Inicio, tocar **Iniciar viaje**.
2. En **Foto del vinilo**, tocar **Sacar foto** con un clic normal (sin mantener). La cámara del emulador muestra una sala virtual sin el QR.
3. Aparece que no se encontró el código. Tocar **Sacar otra foto** y **Sacar foto** de nuevo.
4. Repetir hasta la tercera foto. Aparece: "No pudimos verificar el vinilo en 3 intentos…".
5. Tocar **Reportar vinilo dañado**. Aparece "Listo, avisamos al equipo. Te van a contactar para cambiar el vinilo."
6. Quedarse 2 segundos y parar la grabación.
7. Tocar **Cancelar** (para no dejar un viaje abierto).
8. **Grabar la compu:** en <http://localhost:3000>, recargar la página y bajar hasta **Vinilos reportados como dañados**: se ve el reporte con la foto.

### Clip 5 · Sin conexión (Offline First)

1. Empezar a grabar en Inicio.
2. Abrir el panel rápido (arrastrar dos veces desde arriba) y activar **Modo avión**. Cerrar el panel.
3. Arriba aparece el aviso **"Sin conexión. Tus viajes se guardan en el teléfono…"**.
4. Hacer un viaje corto igual que el clip 2, sin la ruta GPX: **Iniciar viaje** → mantener apretado **Sacar foto** → **Usar foto e iniciar** → **Finalizar viaje** → **Finalizar** → mantener apretado **Sacar foto** → **Usar foto y finalizar**. Todo funciona sin conexión: la verificación del QR es en el teléfono.
5. Ir a **Historial** (barra de abajo). El viaje nuevo dice **Sin enviar**, y arriba "Esperando conexión para enviar…". Como no se movió, dice "No computable".
6. Abrir el panel rápido y desactivar **Modo avión**.
7. Esperar unos segundos: el aviso desaparece y el viaje pasa a **Enviado**. Si tarda, tocar **Actualizar**.
8. Parar la grabación.

### Clip 6 · Envíos parciales y aprobación

1. **Preparar:** activar **Modo avión** y hacer **3 viajes cortos** como en el paso 4 del clip 5. Quedan 3 viajes "Sin enviar".
2. En la página del equipo (<http://localhost:3000>), en **Simular fallas de envío**, elegir **Falla uno de cada dos (envíos parciales)**.
3. Empezar a grabar el emulador en **Historial**.
4. Desactivar **Modo avión** y tocar **Actualizar**.
5. Algunos viajes pasan a **Enviado** y otros siguen **Sin enviar**, con el aviso "No pudimos conectar con el servidor. Se vuelve a intentar solo en unos minutos." Quedarse unos segundos.
6. En la página, volver **Simular fallas** a **Ninguna**. En la app, tocar **Actualizar**: todos quedan **Enviado**, sin duplicados.
7. **Grabar la compu:** en la página, tocar **Aprobar** en el viaje del clip 2 (el que tiene km).
8. En la app, tocar **Actualizar**: ese viaje pasa a **Aprobado**.
9. Parar la grabación.

### Clip 7 · Ganancias

1. Empezar a grabar y tocar **Ganancias** en la barra de abajo.
2. Mostrar despacio, bajando con la rueda del mouse:
   - el estimado del mes y lo **ya confirmado** (solo viajes aprobados);
   - **Para cobrar el fijo entero**: días con viajes (de 12) y km pagos del mes (tope 1.500);
   - "No hay mínimo de km";
   - el desglose: aprobados, por aprobar, en revisión, sin pago y sin enviar.
3. Parar la grabación.

---

## 5. La videollamada y el guion de cada uno

**Cómo:** Meet o Zoom con grabación, las tres cámaras prendidas, 1080p. Probar el audio antes. Cada uno comparte su pantalla en su bloque: los clips en los bloques de demo, Figma o Android Studio en los otros.

**Regla:** no leer. Cada uno tiene sus viñetas y lo dice con sus palabras.

| Tiempo | Bloque | Quién | En pantalla |
| --- | --- | --- | --- |
| 0:00–1:00 | 1. Speech de venta | Los tres | Caras, logo y tomas de la app |
| 1:00–1:45 | 2. Diseño y experiencia | Matías | Figma |
| 1:45–3:15 | 3. Demo: iniciar un viaje | Matías | Clips 1 y 2 |
| 3:15–4:30 | 4. Demo: sensores y verificación | Lucas | Clips 3 y 4 |
| 4:30–6:45 | 5. Demo: offline, envíos y ganancias | Tobías | Clips 5, 6 y 7 |
| 6:45–9:00 | 6. Código y calidad | Los tres | Android Studio |
| 9:00–10:00 | 7. Devolución, límites, IA y cierre | Tobías, y cierran los tres | README |

### Bloque 1 · Speech de venta (0:00–1:00) · Los tres

El profesor pidió que el video arranque como una presentación de venta. Cada uno dice una parte mirando a cámara, con energía y sin leer. Es el único bloque que conviene ensayar varias veces.

**Tobías · el gancho (15 s)**

> "¿Cuántas veces por semana hacés el mismo recorrido? Al laburo, a la facultad, a buscar a los chicos. Son kilómetros que hoy no te dejan nada. Con Rodando, esos mismos kilómetros te pagan."

**Matías · para el conductor (20 s)**

> "Te ponemos un vinilo con publicidad en el auto y vos manejás como siempre. La app registra cada viaje con una foto del vinilo y el GPS, aunque no tengas señal. Con el vinilo parcial cobrás $50.000 fijos por mes y $50 por kilómetro: hasta $125.000 por mes, sin dar vueltas de más."

**Lucas · para la marca (20 s)**

> "Y si sos una marca: tu publicidad circula todos los días por el AMBA, y cada viaje llega verificado con fotos y recorrido. Pagás por kilómetros que existieron, no por promesas."

**Los tres · cierre (5 s)**

> "Somos Tobías, Matías y Lucas. Esto es Rodando: ganá rodando."

### Bloque 2 · Diseño y experiencia (1:00–1:45) · Matías

En pantalla: Figma, de los wireframes a la propuesta visual.

- Arrancamos con wireframes de baja fidelidad y llegamos a esta propuesta en Material 3.
- Tres pestañas: Inicio, Historial y Ganancias. Iniciar un viaje es la acción principal: botón grande, a mano del pulgar, porque se usa con el teléfono en un soporte.
- Cada pantalla tiene cinco estados: cargando, contenido, vacío, error y sin conexión.
- Accesibilidad: botones grandes que crecen con la letra, títulos que TalkBack anuncia como encabezados y avisos que lee solo.

### Bloque 3 · Demo: iniciar un viaje (1:45–3:15) · Matías

En pantalla: clips 1 y 2.

- Login de Lucía. Inicio muestra el saludo, la campaña de Pampa Bebidas, el vinilo y cuándo se sincronizó por última vez.
- "Iniciar viaje": la app pide los permisos en el momento en que hacen falta, no al abrir.
- Foto del vinilo: se encuadra, se revisa y la app dice "Vinilo verificado".
- Viaje en curso: tiempo, distancia y el mapa que va dibujando el recorrido. Hay una notificación fija: el viaje sigue aunque se bloquee el teléfono.
- Finalizar: foto final y viaje guardado, con distancia y duración.

### Bloque 4 · Demo: sensores y verificación (3:15–4:30) · Lucas

En pantalla: clips 3 y 4.

- GPS: Fused Location dentro de un servicio en primer plano. Descartamos posiciones con más de 50 m de error y saltos de más de 200 km/h, para no pagar kilómetros que no existieron.
- Verificación: ML Kit busca el código QR del vinilo en la foto, en el teléfono y sin conexión.
- Si no lo encuentra, se repite hasta 3 veces. Después el conductor puede seguir con el viaje "En revisión" o reportar el vinilo dañado, y el reporte le llega al equipo con la foto.
- "Reconocer el QR no prueba que el vinilo siguió puesto todo el viaje. Por eso el equipo aprueba cada viaje mirando las fotos."

### Bloque 5 · Demo: offline, envíos y ganancias (4:30–6:45) · Tobías

En pantalla: clips 5, 6 y 7.

- Sin señal: arriba aparece "Sin conexión", pero el viaje se hace igual y queda "Sin enviar". Al volver la señal se envía solo: WorkManager lo manda aunque la app esté cerrada.
- Envíos parciales: simulamos que el servidor falla uno de cada dos. Llegan algunos, el resto se reintenta y se envía después, sin duplicarse, porque cada viaje tiene un id generado en el teléfono.
- Página del equipo: vemos el viaje con sus fotos y lo aprobamos. En Historial pasa a "Aprobado". Enviado no es lo mismo que aprobado.
- Ganancias: lo confirmado (viajes aprobados) y lo estimado (más los que esperan aprobación). Fijo de $50.000 entero con 12 días con viajes, más $50 por km hasta 1.500 km. Sin mínimo de km, para no incentivar vueltas de más.

### Bloque 6 · Código y calidad (6:45–9:00) · Los tres

En pantalla: Android Studio. Cada uno comparte su pantalla unos 45 segundos. Dejar los archivos abiertos en pestañas antes de grabar (para abrir uno: doble Shift y escribir el nombre).

**Tobías (arquitectura y datos):** `AppContainer.kt` y `ViajeRepositoryImpl.kt`.

- MVVM con capas de Clean Architecture: pantalla, ViewModel, caso de uso, repositorio y fuentes de datos (Room, API, sensores).
- Room es la fuente de verdad: las pantallas leen solo de Room y la red sincroniza por detrás.
- `sincronizarPendientes` sigue con el siguiente viaje aunque uno falle: eso permite los envíos parciales.

**Matías (pantallas):** `UiState.kt` y `HistorialScreen.kt`.

- Cada ViewModel expone un `StateFlow` de `UiState` y la pantalla solo dibuja el estado.
- `collectAsStateWithLifecycle` deja de escuchar cuando la app pasa a segundo plano.
- El estado del envío en Historial: enviando, esperando conexión o reintentando.

**Lucas (sensores y tests):** `LimpiarRecorridoUseCase.kt` y los tests.

- El dominio es Kotlin puro, sin Android: por eso se testea sin emulador.
- Más de 100 tests: ganancia, distancia, limpieza del recorrido, sincronización con envíos parciales y duplicados, y los ViewModels.
- Correr los tests en vivo: en la pestaña *Terminal* de Android Studio, `./gradlew test` (en Windows, `.\gradlew test`). Correrlos una vez antes de la llamada para que la segunda tarde menos. Mostrar **BUILD SUCCESSFUL**.

### Bloque 7 · Devolución, límites, IA y cierre (9:00–10:00) · Tobías, y cierran los tres

En pantalla: README, sección "Limitaciones conocidas".

- Por la devolución de la preentrega: separamos "enviado" de "aprobado", cada viaje guarda su tarifa, sacamos el mínimo de km y probamos pérdida de GPS, interrupciones y envíos parciales.
- Limitaciones: la API es simulada, la verificación no es una prueba total, y el alta del conductor y el cambio de vinilo quedaron diseñados pero no implementados.
- Próximo paso: hoy verificamos con un QR porque se lee en el teléfono sin conexión y casi no falla. Para la próxima versión queremos un modelo de visión (TensorFlow Lite, también en el teléfono) que reconozca el diseño del vinilo sobre el auto, sin QR. Igual vamos a seguir combinándolo con el GPS y la revisión del equipo.
- Uso de IA: usamos Claude como asistente para código y documentos, y lo declaramos en cada PR. Las decisiones de negocio y de alcance fueron nuestras, y probamos todo en el emulador.
- Cierre, cada uno una frase: qué aprendió o qué le sumaría a la próxima versión.

---

## 6. Edición y entrega

1. Editar con **CapCut** o **Clipchamp** (viene con Windows).
2. Poner los clips en los bloques de demo, acelerar las esperas (GPS, envíos) y cortar silencios y trabas.
3. Revisar que dure **10 minutos o menos**.
4. Subir a **YouTube como "Oculto"** o a **Google Drive** con acceso "Cualquier persona con el enlace". Probar el link en una ventana de incógnito antes de entregar.

### Checklist

- [ ] App corriendo desde `main` actualizado.
- [ ] Clips 1 a 7 grabados y revisados.
- [ ] Figma abierto en la página "Rodando".
- [ ] Android Studio con los archivos del bloque 6 en pestañas.
- [ ] Tests corridos una vez antes.
- [ ] Un ensayo completo con cronómetro.
- [ ] Link probado en incógnito.
