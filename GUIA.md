# GUÍA: Neovim + LazyVim — "LazyVim for Ambitious Developers" (Dusty Phillips)

No asume conocimiento previo — la mantiene Claude Code sesión a
sesión. Cada sesión cubre una tanda del material (tamaño según formato:
~2-4 secciones del libro, copiadas como texto), explicada
en español y conectada con práctica hecha a mano.
Prácticas: ver EJERCICIOS.md.

## INICIO RÁPIDO

- Último punto estudiado: cap. 1, hasta la 1.5 "Setting Up Your Terminal Font" INCLUIDA (la próxima tanda arranca en la 1.6 "Install Neovim")
- Última tanda: Sesión #03 (2026-12-01, en la sesión de Claude vim-s01)
- PRÓXIMA SESIÓN: `/rename vim-s02`
  (el nombre de la sesión de Claude sale SIEMPRE de esta línea, no se
  calcula: es un contador distinto al de las tandas, porque una sesión
  de Claude puede cubrir 2-3 tandas. Claude la actualiza al cerrar.)
- Prácticas pendientes: ninguna todavía — esta línea lista SOLO lo
  pendiente (nombres, sin historial); estados completos, fechas y
  repasos viven en EJERCICIOS.md (fuente de verdad)
- Último triage (`/pendientes`): nunca todavía
- Último examen (`/examen`): nunca todavía
- Entorno verificado (2026-11-30): NVIM 0.12.6 · LazyVim 16.0.1 · OpenJDK 27 · Maven 3.10 · ttyper 1.6

## VOCABULARIO (solo si el material está en otro idioma; una fila por término nuevo)

| Original                             | Español | En una frase |
| ------------------------------------ | ------- | ------------ |
| modal editing | edición modal | Las mismas teclas escriben u ordenan según el modo |
| improved | mejorado | La "im" de Vim: Vi improved |
| stream editor (sed) | editor de flujo | Edita texto que pasa por una cadena de comandos de la terminal |
| RSI | lesión por esfuerzo repetitivo | Lo que Vim evita con teclas sueltas en vez de acordes |
| lock-in | encierro (dependencia de un proveedor) | Quedar atado a un producto cerrado |
| fork | bifurcación | Copiar un proyecto y seguirlo por separado |
| out-of-the-box | recién instalado, de fábrica | Cómo funciona algo sin configurarlo |
| distribution | distribución | Neovim con plugins y configuración ya armados |
| keybindings | atajos de teclado | Qué tecla dispara qué acción |
| muscle memory | memoria muscular | Lo que los dedos hacen solos sin pensar |
| GPU accelerated | acelerada por GPU | Terminal que dibuja con la placa de video |
| glyph | glifo | El dibujo de un carácter o ícono en una fuente |
| patched font | fuente parcheada | Fuente normal con miles de íconos agregados (Nerd Font) |

============================================================
(ACÁ VAN LAS SESIONES — Claude agrega la SESIÓN #01 en la primera
clase y sigue numerando hacia abajo, una sección por sesión, usando
el formato CORTO de referencia del final del archivo. Cuando este
archivo supere ~500 líneas, Claude mueve las sesiones viejas a
GUIA-ARCHIVO.md — ver la regla en CLAUDE.md.)
============================================================

SESIÓN #01 — 2026-12-01 — Por qué Vim (cap. 1: intro + 1.1 hasta "Open Ecosystem"; contexto)
- Edición modal: las mismas teclas escriben (modo insert) u ordenan (modo normal). Base de todo el libro.
- Árbol: ed (1971) → ex → vi → Vim ("Vi improved") → Neovim; LazyVim es una configuración sobre Neovim, no un editor.
- ex sobrevive como el modo de `:` (`:w`, `:q`, `:s`): comandos por líneas y rangos.
- Razones del autor: salud (teclas sueltas, sin acordes; RSI), arranque instantáneo, velocidad y ecosistema abierto.
- La "emulación de vi" de otros programas (Obsidian, IDEs) es una imitación con registros propios.
- Ejercicios de la tanda: ninguno (capítulo de contexto)
- Dudas: `p` en Obsidian no pega del portapapeles → registros internos; arreglado con Vimrc Support + `.obsidian.vimrc`
- PRÓXIMO PASO: seguir el cap. 1 después de "Open Ecosystem"

SESIÓN #02 — 2026-12-01 — Neovim y LazyVim (cap. 1: 1.2 y 1.3 completas; contexto)
- Neovim es un fork de Vim (2014) para modernizarlo; su función decisiva es Lua para plugins y configuración.
- Casi todo plugin de Vim corre en Neovim, pero no al revés; LazyVim solo funciona en Neovim.
- Neovim recién instalado es "soso": por eso existen las distribuciones (Neovim + plugins + config que los hace convivir).
- "LazyVim es Vim": la edición es idéntica; lo propio son los plugins elegidos y los atajos sin choques.
- Tu config de `~/.config/nvim` es Lua: es lo que vas a leer línea por línea en F3.
- Ejercicios de la tanda: ninguno (contexto)
- Dudas: el `:` es el prompt de ex (respondido bien a medias, completado)
- PRÓXIMO PASO: cap. 1, sección 1.4 "Choosing a Terminal"

SESIÓN #03 — 2026-12-01 — Terminal y fuente (cap. 1: 1.4 y 1.5 completas; contexto)
- Neovim es un programa de terminal; el autor no le ve ventaja a las GUIs para empezar.
- Conviene una terminal acelerada por GPU; recomienda Kitty (la que ya usás: `TERM=xterm-kitty`).
- LazyVim necesita una Nerd Font (fuente con miles de íconos) para íconos de archivo y marcos.
- Tu Kitty ya usa JetBrains Mono Nerd Font (fuente parcheada): no hay nada que instalar.
- Señal de fuente rota: cuadraditos o signos de pregunta en lugar de íconos.
- Ejercicios de la tanda: ninguno (contexto)
- Dudas: qué se pierde sin LazyVim → bien; faltaba nombrar que la edición sigue idéntica
- PRÓXIMO PASO: cap. 1, sección 1.6 "Install Neovim"

# ============================================================
# FORMATO DE CADA SESIÓN (referencia para Claude — copiar y llenar)
# Formato CORTO obligatorio: 5-8 bullets, SIN bloques de código ni
# contenido repetido del chat (eso ya vive en el chat, el material y
# los archivos de práctica). Sin narrar las dudas (tema + veredicto
# en una línea). Máximo ~15 líneas por sesión.
# ============================================================

SESIÓN #NN — [fecha] — [tema] (punto exacto del material, % avance)
- [idea clave 1, una línea]
- [idea clave 2...]
- Ejercicios de la tanda: [nombre + pendiente/completado, o "ninguno"]
- Nota del profe: [solo si la hubo, una línea]
- Dudas: [tema + bien/corregido en una línea, o "ninguna"]
- PRÁCTICAS CREADAS: [#NN o "ninguna"]
- PRÓXIMO PASO: [una línea]
