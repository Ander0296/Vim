---
description: Explica la tanda que pegué en material/tanda.txt (repetible, una vez por tanda)
argument-hint: [opcional: qué secciones, ej "cap. 2, secciones 2.1 a 2.4" o "2 pantallazos del cap. 9"]
---

Tanda nueva. $ARGUMENTS

El material está en `material/tanda.txt`: el texto de la tanda que
copié de la web del libro. El tamaño lo decido yo, según lo que me
parece bueno ver sin saturarme (no va por capítulo): explicá todo lo
pegado. Si hay pantallazos, los pego en el chat.

Leelo ENTERO con Read y, en el mismo movimiento, dejalo VACÍO (Write
con contenido vacío) para que yo pegue ahí la tanda siguiente; no
guardes copia. Si está vacío o no existe, decímelo en una línea (si
faltaba, crealo vacío) y frená hasta que lo pegue.

El libro está en INGLÉS y no lo domino: cada término o frase que cites
va con su traducción al lado, sin excepciones, y los términos nuevos
van a la tabla VOCABULARIO de `GUIA.md`. Y si un atajo o un
comportamiento del libro puede no coincidir con el LazyVim 16
instalado, verificalo antes de enseñarlo y marcalo como NOTA DEL PROFE
(regla "EL LIBRO PUEDE ESTAR DESFASADO" de CLAUDE.md).

Aplicá el **flujo por tanda** completo de CLAUDE.md (no lo leas con
Read: ya lo tenés cargado), respetando el presupuesto de contexto:

1. Leé `material/tanda.txt` y dejalo vacío (ver arriba).
2. Si el material está en un idioma que no domino: TRADUCÍ FIEL Y
   COMPLETO cada pieza REESCRIBIENDO entero el único archivo privado
   `traducciones/Tanda actual.md` (flujo, paso 2), con `## Página X`, sin
   saltear nada, el código idéntico y tus aportes aparte como
   "🧑‍🏫 Del profe". Si ya está en español, explicámelo pieza por pieza
   sin saltear conceptos.
3. En el chat NO repitas la traducción: qué piezas quedaron, los puntos
   clave en una línea cada uno y lo que haga falta para entender. Si
   algo no tiene base previa, frená y explicá la base primero.
4. MODO "PRIMERO EL LIBRO" (CLAUDE.md, desde 2026-11-19): este paso
   queda reemplazado por esa regla — como máximo una kata al BANCO, sin
   dármela; los ejercicios del material, solo anotados en el banco.
   Fuera de ese modo: los ejercicios cortos del material hacémelos EN EL CHAT;
   archivo de arranque solo para producir algo completo. Si el tema pide práctica, creala
   con el tipo que corresponda, con el formato de CLAUDE.md: por
   defecto una kata `kNN` (o una `jNN` sobre java-lab desde el cap. 10).
   Preguntas `libNN` solo si no hay forma de practicarlo con teclas, y
   como máximo 2 preguntas cortas.
5. Verificá que entendí con 1-2 preguntas cortas antes de cerrar.

Cuando termines de explicar, en el mismo turno:
- anotá el punto exacto ("cap. 2, hasta la 2.4 incluida") en el
  INICIO RÁPIDO: de ahí sé desde dónde copiar la tanda siguiente;
- actualizá `GUIA.md` con la sesión en FORMATO CORTO (5-8 bullets,
  máx ~15 líneas) y el INICIO RÁPIDO, incluida la línea
  **PRÓXIMA SESIÓN**;
- agregá 1-2 líneas nuevas de COMANDOS a `MECANOGRAFIA.md` y volcá
  cada línea NUEVA a su propio archivo de ttyper, un token por línea
  (append-only);
- agregá las tarjetas 80/20 de esta tanda a `ANKI.txt`
  (autocontenidas, separadas por tab);
- revisá si hace falta crear o actualizar un checklist de `ToDo/`;
- guardá en Engram el punto exacto del material donde quedamos.

Cerrá con el bloque `▶ SIGUE` y **decidí vos si seguimos acá o
cortamos**, aplicando la regla "Cuándo cortar la sesión lo decide
Claude" de CLAUDE.md. Nunca me preguntes "¿seguimos?" a secas: decime
qué conviene y POR QUÉ en una línea (otra tanda acá, `/cambio` a sesión
limpia, o cerrar el día con `/cierre`). Yo puedo pedirte lo contrario,
pero la recomendación la ponés vos.

Si además se cumple alguno de los disparadores de `/examen` (regla
"Cuándo proponer /examen"), sumalo ahí en UNA línea.
