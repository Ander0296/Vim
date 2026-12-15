# PENDIENTES — la deuda del proyecto

**Este archivo NO se lee al inicio de sesión.** Lo lee `/pendientes`, una vez
por semana. Acá vive lo que quedó colgando y NO es una práctica (las
prácticas viven en `EJERCICIOS.md`).

## La regla que hace que esto sirva

**Una referencia suelta no es accionable.** "Falta la página 213" no se puede
triagear nunca: nadie sabe si eso era una figura decorativa, medio capítulo o
un chiste. Toda entrada de este archivo dice **QUÉ** falta, no solo dónde.

Cuando un pedazo del material no llega en una tanda (no se pudo copiar, la
imagen salió ilegible, el audio se cortó), Claude lo clasifica **en el
momento**, en una de estas tres, y lo dice en una línea:

| Clase | Qué es | Qué se hace |
| --- | --- | --- |
| **Hueco de formato** | el material no se pudo pasar (figura, tabla dibujada, notación que el texto plano no transmite) y el concepto NO quedó cubierto por lo de alrededor | entra acá; Claude pide ESE pedazo puntual en la próxima tanda |
| **Diferido a propósito** | contenido salteado con criterio (una solución que sería spoiler, algo que necesita una base que todavía no está) | entra acá, con la condición de rescate |
| **Cubierto igual** | repetía, o el concepto ya quedó explicado con lo de alrededor | **NO entra**: se descarta y se dice en una línea |

La tercera es la más importante. Muchos "salteos" son problemas de formato,
no contenido faltante — meterlos todos en una lista los convierte en una
deuda falsa que se relee para siempre y no se salda nunca.

# ============================================================
# HUECOS DE FORMATO — falta el contenido, hay que recuperarlo
# ============================================================

(vacío)

# ============================================================
# DIFERIDO A PROPÓSITO
# ============================================================

- **Cap. 15 (git desde nvim), decisión del usuario 2026-12-15:** "por ahora no
  quiero aprender git, lo veré más adelante". Queda pendiente: REPASAR lo
  leído (15.1-15.9.1: `Space gs`, menú `Space gh` de stage/reset por pedazos,
  blame, modo diff con `dp`/`do`/`]c`) y LEER el resto del capítulo (lo que
  sigue a la 15.9.1, sin tanda todavía). Por ahora usa solo lazygit
  (`Space gg`). Sin kata ni examen de git hasta entonces.
  Rescate: cuando el usuario decida estudiar git, o al armar el cierre de F1
  (git está en la lista Pareto 80%, así que no se da de baja).

- **Kata de tests de Java (cap. 18), decisión del profe 2026-12-15:** el
  cap. 18 es práctico, pero escribir y correr tests de Java necesita JUnit,
  que el usuario todavía no vio en HeadFirst-Java. Rescate: cuando sepa
  JUnit (o al armar el cierre de F1), crear una kata jNN sobre `java-lab/`
  con `Space tt` / `tr` / `tT` y un breakpoint dentro de un test.

# ============================================================
# DADAS DE BAJA (decisión tomada, no vuelven)
# ============================================================

(vacío)
