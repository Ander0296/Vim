---
description: Explica la tanda que pegué en Tanda actual.md del vault (repetible, una vez por tanda)
argument-hint: [opcional: qué hay en la tanda, ej "páginas 70-78 en texto" o "4 pantallazos"]
---

Tanda nueva. $ARGUMENTS

El texto lo pegué desde Obsidian en
`~/Documents/Vim/50 Libro - LazyVim for Ambitious Developers/Tanda actual.md`
(reemplazando la traducción anterior). Si hay pantallazos, están en la
raíz de `material/`. No entres a `material/visto/`: eso ya está explicado.

Aplicá el **flujo por tanda** completo de CLAUDE.md (no lo leas con
Read: ya lo tenés cargado), respetando el presupuesto de contexto:

1. Leé el material de la tanda en orden de nombre.
2. Si el material está en un idioma que no domino: TRADUCÍ FIEL Y
   COMPLETO cada pieza REESCRIBIENDO entero el único archivo privado
   `~/Documents/Vim/50 Libro - LazyVim for Ambitious Developers/Tanda actual.md`
   (flujo, paso 2), con `## Sección X.Y`, sin saltear nada, los
   comandos y el código idénticos y tus aportes aparte como "🧑‍🏫 Del profe". Si ya
   está en español, explicámelo pieza por pieza sin saltear conceptos.
3. En el chat NO repitas la traducción: qué piezas quedaron, los puntos
   clave en una línea cada uno y lo que haga falta para entender. Si
   algo no tiene base previa, frená y explicá la base primero.
4. Si la tanda trae ejercicios del material, los cortos hacémelos EN EL
   CHAT; y que los haga en mi nvim. Si la tanda cierra un
   capítulo práctico, proponé su kata (respetando el tope de 3).
5. Verificá que entendí con 1-2 preguntas cortas antes de cerrar.

Cuando termines de explicar, en el mismo turno:
- si hubo pantallazos, movelos a `material/visto/` para que la raíz
  quede vacía (el texto del vault ya quedó reemplazado por la traducción);
- actualizá `GUIA.md` con la sesión en FORMATO CORTO (5-8 bullets,
  máx ~15 líneas) y el INICIO RÁPIDO, incluida la línea
  **PRÓXIMA SESIÓN**;
- agregá 1-2 frases nuevas a `MECANOGRAFIA.md` y volcá cada frase
  NUEVA a su propio archivo de ttyper (append-only);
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
