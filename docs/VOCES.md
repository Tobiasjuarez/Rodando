# Rodando · Guion de voces del video

El video ya está editado (9 minutos): falta solo la narración. Cada uno graba sus frases y me las pasa; yo las pongo en su lugar exacto, así que **no hace falta grabar mirando el video ni en sincronía**.

## Cómo grabar

1. Mirá **Rodando_guia_para_grabar.mp4**: abajo aparece qué dice cada uno, cuándo y el código de cada frase.
2. Grabá **cada frase en un archivo aparte** y nombralo con su código y tu nombre: `S03-matias.m4a`, `S05-2-matias.m4a`. Sirve la app de notas de voz del celular.
3. Lugar callado y sin eco: una habitación con ropa, cortinas o una cama suena mucho mejor que una cocina o un baño. Celular a un palmo de la boca y un poco de costado, para que no se escuchen los soplidos.
4. Dejá un segundo de silencio antes y después. Si te trabás, repetí la frase entera en el mismo archivo y avisame cuál es la buena (o grabala de nuevo).
5. Hablá como si se lo contaras a alguien: con energía, sonriendo un poco y sin apurarte. El tiempo de cada frase es el máximo; si sobra, mejor.
6. Pasame los archivos todos juntos (una carpeta de Drive o por WhatsApp).

## Guion completo, en orden

| Código | Minuto | Quién | Qué dice | Máx. |
| --- | --- | --- | --- | --- |
| S02 | 0:04.8 | Tobías | ¿Cuántas veces por semana hacés el mismo recorrido? Al laburo, a la facultad, a buscar a los chicos. Son kilómetros que hoy no te dejan nada. Con Rodando, esos mismos kilómetros te pagan. | 13 s |
| S03 | 0:18.8 | Matías | Te ponemos un vinilo con publicidad en el auto y vos manejás como siempre. La app registra cada viaje con una foto del vinilo y el GPS, aunque no tengas señal. Con el vinilo parcial cobrás cincuenta mil fijos por mes más cincuenta por kilómetro: hasta ciento veinticinco mil por mes. | 20 s |
| S04 | 0:39.8 | Lucas | Y si sos una marca: tu publicidad circula todos los días por el AMBA, y cada viaje llega verificado con fotos y recorrido. Pagás por kilómetros que existieron, no por promesas. | 14 s |
| S05-1 | 0:54.7 | Tobías | Somos Tobías, | 1 s |
| S05-2 | 0:56.0 | Matías | Matías | 1 s |
| S05-3 | 0:57.2 | Lucas | y Lucas. | 1 s |
| S05-4 | 0:58.5 | Los tres | Esto es Rodando: ¡ganá rodando! | 2 s |
| S11 | 1:04.7 | Matías | Arrancamos con wireframes de baja fidelidad para definir el flujo y el comportamiento de cada pantalla, y de ahí llegamos a esta propuesta visual con Material 3. | 12 s |
| S12 | 1:17.7 | Matías | La app tiene tres pestañas: Inicio, Historial y Ganancias. Iniciar un viaje es la acción principal: un botón grande, a mano del pulgar, porque se usa con el teléfono en un soporte. | 13 s |
| S13 | 1:31.7 | Matías | Cada pantalla tiene sus estados: cargando, contenido, vacío, error y sin conexión. Y pensamos la accesibilidad desde el diseño: botones grandes que crecen con la letra y textos que TalkBack lee bien. | 14 s |
| S21 | 1:50.1 | Matías | Lucía entra con su cuenta. En Android 17, la app pide permiso para conectarse a la red local, donde corre nuestra API simulada. En Inicio ve la campaña activa, el vinilo que tiene puesto y cuánto lleva ganado en el mes. | 18 s |
| S23 | 2:09.2 | Matías | Toca Iniciar viaje. La app pide la ubicación y las notificaciones recién ahora, cuando hacen falta. Después viene la foto del vinilo: Lucía encuadra el código QR y la app lo reconoce en el teléfono. Vinilo verificado: arranca el viaje. | 21 s |
| S24 | 2:31.1 | Matías | Mientras maneja, ve el tiempo, la distancia y el recorrido en el mapa. El GPS corre en un servicio en primer plano, con una notificación fija, así que sigue registrando aunque bloquee el teléfono. | 18 s |
| S25 | 2:50.4 | Matías | Para terminar: Finalizar, y la foto final del vinilo. El viaje se guarda primero en el teléfono, con la distancia, la duración y lo que suma por kilómetro. Fíjense el estado: pasa de Sin enviar a Enviado solo, apenas hay conexión. Y en el detalle quedan el recorrido y las dos fotos. | 25 s |
| S31 | 3:19.4 | Lucas | Para el GPS usamos Fused Location dentro de un servicio en primer plano. Antes de calcular la distancia limpiamos el recorrido: descartamos posiciones con más de cincuenta metros de error y saltos de más de doscientos kilómetros por hora. Así no pagamos kilómetros que no existieron. | 18 s |
| S32 | 3:38.4 | Lucas | La verificación usa ML Kit: busca el código QR del vinilo en la foto y lo compara con el código que tiene asignado. Todo pasa en el teléfono, sin conexión. | 14 s |
| S33 | 3:53.4 | Lucas | Si no lo encuentra, se puede repetir hasta tres veces. Después, el conductor puede seguir con el viaje en revisión o reportar que el vinilo está dañado. El reporte le llega al equipo con la última foto. | 18 s |
| S34 | 4:11.9 | Lucas | Y acá lo ve el equipo de Rodando, para coordinar el cambio del vinilo. | 7 s |
| S35 | 4:20.1 | Lucas | Ojo: reconocer el QR no prueba que el vinilo siguió puesto todo el viaje. Por eso cada viaje lo aprueba el equipo, mirando las fotos. | 10 s |
| S41 | 4:34.5 | Tobías | Ahora, sin señal: activamos el modo avión. Arriba aparece el aviso de sin conexión, pero el viaje se hace igual, foto incluida, porque Room, la base de datos del teléfono, es la fuente de verdad. En Historial queda Sin enviar, esperando conexión. Cuando vuelve la señal, WorkManager lo envía solo, aunque la app esté cerrada. | 32 s |
| S42 | 5:07.3 | Tobías | Ahora algo más difícil: simulamos un servidor que falla uno de cada dos envíos. Con cinco viajes pendientes, llegan algunos y el resto queda reintentando. Después se envían, y sin duplicarse, porque cada viaje tiene un identificador generado en el teléfono. | 25 s |
| S43 | 5:32.9 | Tobías | En la página del equipo vemos cada viaje con sus fotos. Lo aprobamos, y en el Historial de Lucía pasa a Aprobado. Enviado no es lo mismo que aprobado: son dos estados distintos de cada viaje. | 24 s |
| S44 | 5:57.2 | Tobías | Y todo termina en Ganancias. Lo confirmado son solo los viajes aprobados; lo estimado suma los que esperan aprobación. El fijo se cobra entero con doce días con viajes, más cincuenta pesos por kilómetro hasta mil quinientos. No hay mínimo de kilómetros, para no incentivar vueltas de más. | 26 s |
| S51 | 6:27.6 | Tobías | La app sigue MVVM con capas de Clean Architecture: pantallas en Compose, ViewModels, casos de uso y repositorios. Room es la fuente de verdad: las pantallas leen solo de Room, y WorkManager sincroniza con la API por detrás. | 17 s |
| S52 | 6:45.6 | Tobías | Este es el corazón de la sincronización: recorre los viajes pendientes y, si uno falla, cuenta el error y sigue con el siguiente. Eso es lo que permite los envíos parciales. | 13 s |
| S53 | 6:59.6 | Matías | Cada pantalla tiene un único estado, UiState: cargando, contenido, vacío, error u offline. El ViewModel lo expone como StateFlow, y la pantalla solo lo dibuja. | 12 s |
| S54 | 7:12.6 | Matías | Por ejemplo, el estado del envío sale de WorkManager: enviando, esperando conexión o reintentando. Historial lo muestra en vivo. | 10 s |
| S55 | 7:23.6 | Lucas | El dominio es Kotlin puro, sin Android. Esta es la limpieza del recorrido: si entre dos puntos habría que ir a más de doscientos kilómetros por hora, es un salto y no se cuenta. | 14 s |
| S56 | 7:38.6 | Lucas | Y como no depende de Android, se testea rápido: más de cien tests unitarios de ganancias, distancia, sincronización con envíos parciales y duplicados, y los ViewModels. | 12 s |
| S61 | 7:54.9 | Tobías | Con la devolución de la preentrega cambiamos cosas importantes: separamos enviado de aprobado, cada viaje guarda su tarifa, sacamos el mínimo de kilómetros y probamos pérdida de GPS, interrupciones y envíos parciales. | 15 s |
| S62 | 8:10.9 | Tobías | También sabemos qué falta: la API es simulada, la verificación no es una prueba total, y el alta del conductor y el cambio de vinilo quedaron diseñados, pero no implementados. | 13 s |
| S63 | 8:24.9 | Tobías | El próximo paso es reemplazar el QR por un modelo de visión, también en el teléfono, que reconozca el diseño del vinilo sobre el auto. Siempre combinado con el GPS y la revisión del equipo. | 14 s |
| S64 | 8:40.0 | Tobías | Usamos Claude como asistente para el código y los documentos, y lo declaramos en cada pull request. Las decisiones de negocio y de alcance fueron nuestras, y probamos todo en el emulador. | 13 s |
| S65-1 | 8:53.9 | Tobías | Gracias por mirarnos. | 1 s |
| S65-2 | 8:55.1 | Los tres | ¡Ganá rodando! | 7 s |

## Tobías · 13 frases

**S02** · minuto 0:04.8 · máximo 13 s

> ¿Cuántas veces por semana hacés el mismo recorrido? Al laburo, a la facultad, a buscar a los chicos. Son kilómetros que hoy no te dejan nada. Con Rodando, esos mismos kilómetros te pagan.

**S05-1** · minuto 0:54.7 · máximo 1 s

> Somos Tobías,

**S41** · minuto 4:34.5 · máximo 32 s

> Ahora, sin señal: activamos el modo avión. Arriba aparece el aviso de sin conexión, pero el viaje se hace igual, foto incluida, porque Room, la base de datos del teléfono, es la fuente de verdad. En Historial queda Sin enviar, esperando conexión. Cuando vuelve la señal, WorkManager lo envía solo, aunque la app esté cerrada.

**S42** · minuto 5:07.3 · máximo 25 s

> Ahora algo más difícil: simulamos un servidor que falla uno de cada dos envíos. Con cinco viajes pendientes, llegan algunos y el resto queda reintentando. Después se envían, y sin duplicarse, porque cada viaje tiene un identificador generado en el teléfono.

**S43** · minuto 5:32.9 · máximo 24 s

> En la página del equipo vemos cada viaje con sus fotos. Lo aprobamos, y en el Historial de Lucía pasa a Aprobado. Enviado no es lo mismo que aprobado: son dos estados distintos de cada viaje.

**S44** · minuto 5:57.2 · máximo 26 s

> Y todo termina en Ganancias. Lo confirmado son solo los viajes aprobados; lo estimado suma los que esperan aprobación. El fijo se cobra entero con doce días con viajes, más cincuenta pesos por kilómetro hasta mil quinientos. No hay mínimo de kilómetros, para no incentivar vueltas de más.

**S51** · minuto 6:27.6 · máximo 17 s

> La app sigue MVVM con capas de Clean Architecture: pantallas en Compose, ViewModels, casos de uso y repositorios. Room es la fuente de verdad: las pantallas leen solo de Room, y WorkManager sincroniza con la API por detrás.

**S52** · minuto 6:45.6 · máximo 13 s

> Este es el corazón de la sincronización: recorre los viajes pendientes y, si uno falla, cuenta el error y sigue con el siguiente. Eso es lo que permite los envíos parciales.

**S61** · minuto 7:54.9 · máximo 15 s

> Con la devolución de la preentrega cambiamos cosas importantes: separamos enviado de aprobado, cada viaje guarda su tarifa, sacamos el mínimo de kilómetros y probamos pérdida de GPS, interrupciones y envíos parciales.

**S62** · minuto 8:10.9 · máximo 13 s

> También sabemos qué falta: la API es simulada, la verificación no es una prueba total, y el alta del conductor y el cambio de vinilo quedaron diseñados, pero no implementados.

**S63** · minuto 8:24.9 · máximo 14 s

> El próximo paso es reemplazar el QR por un modelo de visión, también en el teléfono, que reconozca el diseño del vinilo sobre el auto. Siempre combinado con el GPS y la revisión del equipo.

**S64** · minuto 8:40.0 · máximo 13 s

> Usamos Claude como asistente para el código y los documentos, y lo declaramos en cada pull request. Las decisiones de negocio y de alcance fueron nuestras, y probamos todo en el emulador.

**S65-1** · minuto 8:53.9 · máximo 1 s

> Gracias por mirarnos.

## Matías · 11 frases

**S03** · minuto 0:18.8 · máximo 20 s

> Te ponemos un vinilo con publicidad en el auto y vos manejás como siempre. La app registra cada viaje con una foto del vinilo y el GPS, aunque no tengas señal. Con el vinilo parcial cobrás cincuenta mil fijos por mes más cincuenta por kilómetro: hasta ciento veinticinco mil por mes.

**S05-2** · minuto 0:56.0 · máximo 1 s

> Matías

**S11** · minuto 1:04.7 · máximo 12 s

> Arrancamos con wireframes de baja fidelidad para definir el flujo y el comportamiento de cada pantalla, y de ahí llegamos a esta propuesta visual con Material 3.

**S12** · minuto 1:17.7 · máximo 13 s

> La app tiene tres pestañas: Inicio, Historial y Ganancias. Iniciar un viaje es la acción principal: un botón grande, a mano del pulgar, porque se usa con el teléfono en un soporte.

**S13** · minuto 1:31.7 · máximo 14 s

> Cada pantalla tiene sus estados: cargando, contenido, vacío, error y sin conexión. Y pensamos la accesibilidad desde el diseño: botones grandes que crecen con la letra y textos que TalkBack lee bien.

**S21** · minuto 1:50.1 · máximo 18 s

> Lucía entra con su cuenta. En Android 17, la app pide permiso para conectarse a la red local, donde corre nuestra API simulada. En Inicio ve la campaña activa, el vinilo que tiene puesto y cuánto lleva ganado en el mes.

**S23** · minuto 2:09.2 · máximo 21 s

> Toca Iniciar viaje. La app pide la ubicación y las notificaciones recién ahora, cuando hacen falta. Después viene la foto del vinilo: Lucía encuadra el código QR y la app lo reconoce en el teléfono. Vinilo verificado: arranca el viaje.

**S24** · minuto 2:31.1 · máximo 18 s

> Mientras maneja, ve el tiempo, la distancia y el recorrido en el mapa. El GPS corre en un servicio en primer plano, con una notificación fija, así que sigue registrando aunque bloquee el teléfono.

**S25** · minuto 2:50.4 · máximo 25 s

> Para terminar: Finalizar, y la foto final del vinilo. El viaje se guarda primero en el teléfono, con la distancia, la duración y lo que suma por kilómetro. Fíjense el estado: pasa de Sin enviar a Enviado solo, apenas hay conexión. Y en el detalle quedan el recorrido y las dos fotos.

**S53** · minuto 6:59.6 · máximo 12 s

> Cada pantalla tiene un único estado, UiState: cargando, contenido, vacío, error u offline. El ViewModel lo expone como StateFlow, y la pantalla solo lo dibuja.

**S54** · minuto 7:12.6 · máximo 10 s

> Por ejemplo, el estado del envío sale de WorkManager: enviando, esperando conexión o reintentando. Historial lo muestra en vivo.

## Lucas · 9 frases

**S04** · minuto 0:39.8 · máximo 14 s

> Y si sos una marca: tu publicidad circula todos los días por el AMBA, y cada viaje llega verificado con fotos y recorrido. Pagás por kilómetros que existieron, no por promesas.

**S05-3** · minuto 0:57.2 · máximo 1 s

> y Lucas.

**S31** · minuto 3:19.4 · máximo 18 s

> Para el GPS usamos Fused Location dentro de un servicio en primer plano. Antes de calcular la distancia limpiamos el recorrido: descartamos posiciones con más de cincuenta metros de error y saltos de más de doscientos kilómetros por hora. Así no pagamos kilómetros que no existieron.

**S32** · minuto 3:38.4 · máximo 14 s

> La verificación usa ML Kit: busca el código QR del vinilo en la foto y lo compara con el código que tiene asignado. Todo pasa en el teléfono, sin conexión.

**S33** · minuto 3:53.4 · máximo 18 s

> Si no lo encuentra, se puede repetir hasta tres veces. Después, el conductor puede seguir con el viaje en revisión o reportar que el vinilo está dañado. El reporte le llega al equipo con la última foto.

**S34** · minuto 4:11.9 · máximo 7 s

> Y acá lo ve el equipo de Rodando, para coordinar el cambio del vinilo.

**S35** · minuto 4:20.1 · máximo 10 s

> Ojo: reconocer el QR no prueba que el vinilo siguió puesto todo el viaje. Por eso cada viaje lo aprueba el equipo, mirando las fotos.

**S55** · minuto 7:23.6 · máximo 14 s

> El dominio es Kotlin puro, sin Android. Esta es la limpieza del recorrido: si entre dos puntos habría que ir a más de doscientos kilómetros por hora, es un salto y no se cuenta.

**S56** · minuto 7:38.6 · máximo 12 s

> Y como no depende de Android, se testea rápido: más de cien tests unitarios de ganancias, distancia, sincronización con envíos parciales y duplicados, y los ViewModels.

## Los tres · 2 frases

**S05-4** · minuto 0:58.5 · máximo 2 s

> Esto es Rodando: ¡ganá rodando!

**S65-2** · minuto 8:55.1 · máximo 7 s

> ¡Ganá rodando!

