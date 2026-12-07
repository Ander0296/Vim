---
description: Entrego una práctica terminada para que la corrijas
argument-hint: [kata (kNN/jNN)]
---

Terminé una práctica. $ARGUMENTS

Las teclas NO me las pidas: leelas vos de `~/.local/state/nvim/teclas.log`
(se vacía al abrir nvim; la tecla que sigue a un operador puede salir
duplicada). Solo si el log no corresponde a la práctica, decímelo y
preguntame.

Cómo se prueba acá (regla "Cómo se PRUEBA" de CLAUDE.md):
- kata de texto (kNN): CERO diferencias entre `trabajo.txt` y
  `objetivo.txt` (verificalo vos con `diff`), más la ruta de teclas del log.
- kata sobre Java (jNN): qué hice y qué vi (test en verde, rename
  aplicado, variable inspeccionada); los errores del LSP o Maven, tal cual.

1. Corregí la RUTA EN DETALLE **en el chat**: qué estuvo bien, qué se
   podía decir más "gramatical" (operador + movimiento/objeto, conteo,
   `.`) o más corto, y POR QUÉ. Pistas primero, no la ruta completa de
   entrada. Sin flechas ni mouse es la única regla: no me juzgues contra
   un par.
2. Si pegué un error de nvim, del LSP o de Maven, traducímelo y explicámelo con
   calma: entender errores es parte del aprendizaje.
3. En `EJERCICIOS.md`, corrección de **3 líneas como máximo** (qué
   estuvo bien, qué estuvo mal, por qué). El detalle largo va al chat.
4. Si quedó completada: movela con su corrección a
   `EJERCICIOS-ARCHIVO.md`. Si salió BIEN no se agenda repaso; si salió MAL, UN repaso a ~3 días.
5. Si el error que cometí ya lo había cometido antes, o si un
   checklist de `ToDo/` ya lo cubría, decímelo y actualizá el
   checklist según la regla de esa carpeta.

No edites mi archivo de arranque: ese es mi lugar de trabajo. Las
correcciones van al chat y a `EJERCICIOS.md`.

Cerrá con el bloque `▶ SIGUE`.
