# RUTA — el plan completo: del libro a ser pro en Neovim para programar Java

Este archivo define las FASES del proyecto. La fase actual lleva la
marca (⬅ FASE ACTUAL). Los detalles finos de cada fase se definen AL
LLEGAR, con lo vigente en ese momento.

## Lo que NUNCA cambia (en todas las fases)

- Las sesiones numeradas, Engram, GUIA.md y EJERCICIOS.md.
- Yo hago toda la práctica a mano; Claude explica, corrige y guía.
- Los repasos: Anki diario + `/examen` cada ~2 semanas + UN repaso de lo
  que sale mal ("práctica liviana").
- git lo maneja el profe: pull al abrir, commit + push al cerrar.
- Todo en español; lo citado en inglés, traducido al lado.
- Lo instalado gana sobre el libro: si no coinciden, se verifica en mi
  máquina y se anota como NOTA DEL PROFE.
- Mi config vive en `~/.config/nvim` y la escribo yo, a mano, con su
  propio git: este repo registra lo aprendido, nunca copia la config.

## FASE 1 — LazyVim for Ambitious Developers (⬅ FASE ACTUAL)

Objetivo: terminar los 20 capítulos ENTENDIENDO, no solo leyendo: la
gramática modal, la navegación, los pickers y las herramientas de
programación de LazyVim, sobre la versión instalada (LazyVim 16).

Cómo: tandas de texto + ejercicios cortos en el chat + una kata por
capítulo práctico. Desde el cap. 10, katas sobre `java-lab/` (LSP,
navegación, debug y tests de Java).

Termina cuando: los 20 capítulos están explicados, PENDIENTES.md en
cero, los repasos individuales al día, y pasé la prueba de victoria
EN VIVO, sin material al lado:
- una kata NUEVA de gramática modal (operador + movimiento/objeto)
  resuelta sin flechas ni mouse;
- sobre `java-lab/`: ir a la definición, ver las referencias,
  renombrar un método, poner un breakpoint y correr un test, todo
  desde nvim y sin preguntar ningún atajo.

## FASE 2 — Practical Vim (Vim puro, a fondo)

Objetivo: pasar de "uso LazyVim" a "entiendo Vim": el modelo que está
debajo de todos los atajos, con "Practical Vim" 2ª ed. (Drew Neil).

- Primera tarea de la fase: crear `ToDo/practical-vim-vs-lazyvim.md`
  con cada choque entre el libro (Vim puro) y LazyVim, VERIFICADO en
  la config instalada (ej.: `s`/`S` → flash, `gs` → mini.surround).
- Material: el PDF lo aporto yo; el texto sale con `pdftotext`. El PDF
  nunca va a git (`*.pdf` en `.gitignore`).
- Los repasos individuales de F1 que queden se terminan acá.

Termina cuando: el libro está cubierto (con el Pareto que se fije al
llegar), el checklist de choques está completo, y resuelvo en vivo una
kata de macro o de `:g`/`:normal` sobre un archivo Java de 50+ líneas.

## FASE 3 — Mi config, entendida línea por línea

Objetivo: que `~/.config/nvim` sea MÍA: cada línea escrita a mano y
explicable.
- Recorrer la config actual: qué viene de LazyVim, qué es mío, qué
  sobra.
- Ajustar keymaps, opciones y plugins a mi forma real de trabajar en
  Java (cada cambio con su porqué en un comentario).
- Herramientas y plugins concretos: se eligen AL LLEGAR, con lo vigente.

Termina cuando: puedo explicar en voz alta, sin mirar nada, qué hace
cada archivo de mi config y por qué está.

## FASE 4 — Pro en Neovim para Java

- Trabajar un proyecto Java real (ej.: HeadFirst-Java o el que esté
  activo) SOLO desde nvim: editar, navegar, refactorizar, debuggear,
  testear y git.
- `/examen` final integrador con Claude: tareas reales cronometradas.

Termina cuando: 2 semanas seguidas programando Java solo con nvim,
sin abrir un IDE, y el examen final aprobado.

## Decisiones que se toman AL LLEGAR (a propósito no se fijan hoy)

- El contenido exacto de `java-lab/` (al llegar al cap. 10).
- El Pareto de Practical Vim (F2).
- Plugins y herramientas de F3 (cambian; se busca lo vigente).
