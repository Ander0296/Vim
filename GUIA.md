# GUÍA: Neovim + LazyVim — "LazyVim for Ambitious Developers" (Dusty Phillips)

No asume conocimiento previo — la mantiene Claude Code sesión a
sesión. Cada sesión cubre una tanda del material (tamaño según formato:
~2-4 secciones del libro, copiadas como texto), explicada
en español y conectada con práctica hecha a mano.
Prácticas: ver EJERCICIOS.md.

## INICIO RÁPIDO

- Último punto estudiado: cap. 9 CERRADO (hasta la 9.7); la próxima tanda arranca en el cap. 10 (LSP: se arma java-lab/).
- Última tanda: Sesión #37 (2026-12-09, en la sesión de Claude vim-s22)
- PRÓXIMA SESIÓN: `/rename vim-s23`
  (el nombre de la sesión de Claude sale SIEMPRE de esta línea, no se
  calcula: es un contador distinto al de las tandas, porque una sesión
  de Claude puede cubrir 2-3 tandas. Claude la actualiza al cerrar.)
- Prácticas pendientes: k05, k06, k07 — esta línea lista SOLO lo
  pendiente (nombres, sin historial); estados completos, fechas y
  repasos viven en EJERCICIOS.md (fuente de verdad)
- Último triage (`/pendientes`): nunca todavía
- Último examen (`/examen`): 2026-12-02 (cap. 2: Insert, Visual, Command — los 3 sólidos, 1.ª vez)
- Entorno verificado (2026-11-30): NVIM 0.12.6 · LazyVim 16.0.1 · OpenJDK 27 · Maven 3.10 · ttyper 1.6

## VOCABULARIO (solo si el material está en otro idioma; una fila por término nuevo)

| Original                             | Español | En una frase |
| ------------------------------------ | ------- | ------------ |
| modal editing | edición modal | Las mismas teclas escriben u ordenan según el modo |
| improved | mejorado | La "im" de Vim: Vi improved |
| stream editor (sed) | editor de flujo | Edita texto que pasa por una cadena de comandos de la terminal |
| home row | fila de inicio | La fila del teclado donde descansan los dedos |
| count | conteo | Número antes de un comando para repetirlo (`5j`) |
| gutter | margen (de números) | Columna izquierda con números de línea y señales |
| find / 'til | buscar / hasta | `f` salta AL carácter; `t` salta justo ANTES |
| whitespace | espacio en blanco | Espacios, tabs y saltos de línea |
| caret | acento circunflejo | La tecla `^` (Shift-6) |
| RSI | lesión por esfuerzo repetitivo | Lo que Vim evita con teclas sueltas en vez de acordes |
| lock-in | encierro (dependencia de un proveedor) | Quedar atado a un producto cerrado |
| fork | bifurcación | Copiar un proyecto y seguirlo por separado |
| out-of-the-box | recién instalado, de fábrica | Cómo funciona algo sin configurarlo |
| distribution | distribución | Neovim con plugins y configuración ya armados |
| no-brainer | obvio | Algo que no hace falta pensar: se queda |
| barebones | mínimo, pelado | Lo justo y nada más (como el `init.lua` de LazyVim) |
| keybinding | atajo de teclado | Tecla o combinación asignada a una acción |
| merge | fusionar | Sumar dos configuraciones; lo repetido lo gana la tuya |
| positional argument | argumento posicional | Valor que se identifica por su lugar, sin nombre |
| named argument | argumento con nombre | Valor que se identifica por su nombre (`keys = ...`) |
| callback | función de retorno ("llamame de vuelta") | Función que entregás para que otro la ejecute cuando pase algo |
| leader | tecla líder | Prefijo de los atajos propios; en LazyVim es `Space` |
| angle brackets | signos < > | Marcan teclas especiales: `<Space>`, `<BS>`, `<leader>` |
| keybindings | atajos de teclado | Qué tecla dispara qué acción |
| muscle memory | memoria muscular | Lo que los dedos hacen solos sin pensar |
| GPU accelerated | acelerada por GPU | Terminal que dibuja con la placa de video |
| glyph | glifo | El dibujo de un carácter o ícono en una fuente |
| patched font | fuente parcheada | Fuente normal con miles de íconos agregados (Nerd Font) |
| stable release | versión estable | Versión numerada y probada |
| nightly build | compilación nocturna | Lo último de `master`, sin garantía |
| package manager | gestor de paquetes | Instala programas: pacman, apt, brew |
| treesitter | (parser de código) | Arma el árbol del código para colores y navegación |
| environment variable | variable de entorno | Valor que la shell le pasa a los programas (`NVIM_APPNAME`) |
| clean slate | borrón y cuenta nueva | Empezar sin nada viejo |
| starter template | plantilla de inicio | Molde de config que se copia una vez |
| backup | respaldo | Copia de seguridad (`mv` a `.bak`) |
| dashboard | panel de inicio | Pantalla que abre `nvim` sin archivo |
| plugin manager | gestor de plugins | Instala, actualiza y carga plugins (Lazy.nvim) |
| floating window | ventana flotante | Ventana encima del resto, con atajos propios |
| leader key | tecla líder | Prefijo de atajos; en LazyVim es Espacio |
| lockfile | archivo de bloqueo | Anota la versión exacta de cada plugin (`lazy-lock.json`) |
| put | poner | `p`: pone el contenido de un registro después del cursor |
| redo | rehacer | Deshacer un deshacer (`Ctrl-r` en Normal) |
| append | agregar al final | `a`: insertar después del cursor |
| register | registro | Cajón con nombre donde Vim guarda texto copiado o borrado |
| home row | fila guía | La fila donde descansan los dedos (asdf jklñ) |
| remap | reasignar | Cambiar qué hace una tecla |
| mnemonic | mnemotecnia | Truco para acordarse de algo (`o` = open) |
| open a line | abrir una línea | Lo que hacen `o`/`O`: línea nueva y a escribir |
| Visual mode | modo Visual | El modo de seleccionar texto (`v`) |
| Command mode | modo de comandos | El de `:`: se escriben comandos ex |
| ex command | comando ex | Orden escrita tras `:` (`:w`, `:q`, `:help`), heredada del editor ex |
| tab completion | autocompletado con Tab | Completar el comando o la ruta con Tab |
| picker | selector | Ventana con lista filtrable + vista previa para elegir algo |
| fuzzy search | búsqueda difusa | Coinciden las letras en orden aunque haya otras en el medio |
| smart case | mayúsculas inteligentes | Sin mayúsculas ignora el caso; con una mayúscula lo respeta |
| working directory | directorio de trabajo | La carpeta actual de nvim (`:pwd`, se cambia con `:cd`) |
| cwd (current working directory) | directorio de trabajo actual | Donde estaba la terminal al abrir nvim |
| root directory | directorio raíz | La "casa" del proyecto del archivo actual (`pom.xml`, `.git`) |
| language server (LSP) | servidor de lenguaje | Programa aparte que entiende el código y se lo explica al editor |
| tree view | vista de árbol | Carpetas que se despliegan y pliegan, como en un IDE |
| trailing slash | barra al final | La `/` final que marca que el nombre es una carpeta |
| yank | tirar de, arrancar | Copiar en Vim (`y`); en el explorador, copiar un archivo |
| Miller columns | columnas de Miller | Carpetas en columnas, una al lado de la otra (Finder de Mac, mini.files) |
| sync | sincronizar | En mini.files, `=` aplica al disco lo que editaste |
| third-party plugin | plugin de terceros | Plugin que LazyVim no conoce: lo configurás y lo cuidás vos |
| due diligence | investigación previa | Revisar por tu cuenta que algo no choque antes de instalarlo |
| tradeoff | compromiso, costo-beneficio | Ganar algo aceptando perder otra cosa |
| plugin override | sobrescritura de plugin | Tu archivo que cambia la config que LazyVim trae de un plugin |
| best-in-class | el mejor de su clase | La mejor opción disponible de su tipo |
| nuts and bolts | lo básico práctico ("tuercas y tornillos") | Los detalles concretos de cómo funciona algo |
| motion | movimiento | Comando que lleva el cursor a otro lugar (`w`, `f`, `G`) |
| verb / operator | verbo / operador | Comando que actúa sobre el texto que abarca un movimiento (`d`) |
| count | conteo | Número que repite el movimiento o el verbo (`3w`) |
| operator-pending | pendiente de operador | Estado en que Vim espera el movimiento después de un verbo |
| dot repeat | repetición con punto | `.` repite el último cambio donde esté el cursor |
| recording (macro) | grabación (macro) | Secuencia de teclas guardada en un registro y reproducida con `@` |
| append mode | modo de agregado | Registro en mayúscula (`qQ`): agrega al final en vez de pisar |
| undo branches | ramas del deshacer | El historial guarda los caminos alternativos, como ramas de git |
| unmatched (bracket) | (llave) sin pareja | La que abre o cierra el bloque donde estás; `]}` salta a ella |
| unimpaired | sin impedimentos | Familia de saltos `[x` / `]x` (anterior/siguiente "algo") |
| diagnostics | diagnósticos | Errores, advertencias y sugerencias marcados con subrayado ondulado |
| git hunk | trozo de git | Pedazo del archivo con cambios sin commitear |
| text object | objeto de texto | Pedazo con forma (palabra, String, paréntesis, función) sobre el que actúa un verbo |
| inside / around | adentro / alrededor | `i` toma solo el contenido; `a` también lo que lo rodea |
| surround | rodear | Agregar, borrar o cambiar la pareja (comillas, paréntesis) alrededor de un texto |
| remote | remoto | Hacer la operación en otro lugar de la pantalla y volver solo |
| buffer | búfer | Un archivo abierto en la memoria de nvim; puede no coincidir con el disco hasta guardar |
| window / pane / split | ventana / panel / división | Un pedazo de pantalla que muestra un buffer |
| alternate file | archivo alternativo | El archivo anterior en esta ventana (`#`); se vuelve con `Space` + acento grave |
| scratch buffer | buffer borrador | Notas por proyecto que se guardan solas |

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

SESIÓN #04 — 2026-12-01 — Instalar Neovim (cap. 1: 1.6 completa, 1.6.1-1.6.4; contexto)
- stable (estable, numerada y probada) vs nightly (nocturna, desde `master`): el libro sugiere empezar en stable.
- Treesitter: parser que arma el árbol del código (clase, método...) para resaltado y navegación; sus parsers se compilan en C.
- Por eso hace falta un compilador de C (`gcc` en Linux; en Windows sin WSL es lo difícil).
- Windows → WSL; MacOS → Homebrew; Linux → el gestor de la distro (`pacman` en Arch).
- Nota del profe: el libro dice 0.11.0; tenés NVIM 0.12.6 por pacman y gcc 16.2.1 → nada que instalar.
- Ejercicios de la tanda: ninguno (contexto)
- Dudas: ninguna
- PRÓXIMO PASO: cap. 1, la sección que sigue a la 1.6.4 "Linux"

SESIÓN #05 — 2026-12-01 — Probar nvim y la instalación de LazyVim (cap. 1: 1.7 completa, 1.8 hasta el Listing 4; contexto + 2º nivel)
- `<Esc>:q!<Enter>`: modo normal → prompt de ex → salir descartando cambios; sin `!` se niega si hay cambios. Primos: `:w`, `:wq`/`:x`, `:q`.
- `:Tutor` existe, pero el libro no lo asume (LazyVim cambia cosas del tutor). `nvim --clean` = nvim sin config, seguro.
- 4 carpetas de nvim: config (`~/.config/nvim`, la tuya), datos (`~/.local/share`: plugins), estado (`~/.local/state`: historial) y caché (`~/.cache`).
- `NVIM_APPNAME` cambia el nombre de esas carpetas: así conviven dos configuraciones.
- lazygit, ripgrep (`rg`: texto) y fd (archivos) son el motor de git y de los pickers; las tres instaladas.
- El starter es un molde (se borra su `.git`); LazyVim es un plugin que se actualiza solo.
- Nota del profe: los `rm -rf` del Listing 1 borran tu config; tu `~/.config/nvim` la versiona el repo de dotfiles.
- Dudas: nightly vs stable → bien; faltaba pesar el riesgo de romper la herramienta diaria
- PRÓXIMO PASO: cap. 1, 1.9 "The Dashboard" (verificado: después del Listing 4 no hay nada)

SESIÓN #06 — 2026-12-01 — Dashboard y Lazy.nvim (cap. 1: 1.9 y 1.10 completas; 2º nivel)
- Dashboard: lo que abre `nvim` sin archivo (en LazyVim 16 lo dibuja snacks); `l` → Lazy, `q` → `:qa`.
- `G` va a la última línea (`gg`, a la primera): movimiento real de Vim, sirve en todos lados.
- Lazy.nvim = el gestor de plugins (carga perezosa → arranque rápido); LazyVim = colección de plugins + config, uno de ellos Lazy.nvim.
- "Space mode" del libro = la tecla líder (`<leader>` = Espacio): un prefijo, no un modo. `<leader>l` abre Lazy.
- Ventana flotante: con atajos propios, en mayúscula. `S` = Sync (install + clean + update); `q` cierra.
- Nota del profe: `S` actualiza y reescribe `lazy-lock.json`; `R` (Restore) vuelve a lo que dice el lockfile. Tu config tiene `checker.notify = false`: la notificación no aparece.
- Ejercicios de la tanda: ninguno. Figuras 1-3 no copiadas: cubierto igual (se ven en vivo).
- Dudas: borrar `share` vs `config` → bien; completado con `lazy-lock.json` y el respaldo en dotfiles. Tabla dentro de un callout necesita línea en blanco.
- PRÓXIMO PASO: cap. 1, 1.11 "A Note on Managing Dot Files" (después: 1.12 Summary, cierre del cap. 1)

SESIÓN #07 — 2026-12-01 — Dot files y resumen (cap. 1: 1.11 y 1.12 completas → CAP. 1 CERRADO; contexto)
- Dot file = archivo oculto (empieza con `.`); la config de casi todo vive así.
- LazyVim no trae "settings sync": la config se lleva entre PCs con un repo de git.
- Bare repo = solo la historia de git, con `$HOME` como carpeta de trabajo: versiona archivos sueltos del home.
- Nota del profe: tu `~/.config` entero ya es un repo (`Ander-Arch`); se versiona `nvim/` con `lazy-lock.json`, nunca `~/.local/share/nvim`.
- Cap. 2 = edición modal: empieza el 80% del proyecto.
- Ejercicios de la tanda: ninguno (contexto). Cap. 1 sin kata (todo contexto).
- PRÓXIMO PASO: cap. 2 desde el principio (Modal Editing)

SESIÓN #08 — 2026-12-01 — Modos Normal e Insert (cap. 2: intro + 2.1 hasta `I`/`A`; 80%)
- Edición modal: la misma tecla hace cosas distintas según el modo (`f` en el dashboard ≠ `f` tras Espacio).
- Modos de verdad (de Vi): Normal (teclas = órdenes) e Insert (teclas = texto). "Dashboard/Space mode" son menús de LazyVim.
- Escape (o `Ctrl-c`) → Normal; `i` antes del cursor, `a` después, `I` inicio de línea (respeta la sangría), `A` final.
- `p` = put; `Ctrl-r` en Normal = redo, en Insert = registros (`Ctrl-r +` pega el portapapeles). En Normal, `"` abre los registros.
- Nota del profe: `p` pega del portapapeles porque LazyVim trae `clipboard=unnamedplus` (en Obsidian: `set clipboard=unnamed` en `.obsidian.vimrc`).
- Escape lejos: Capslock→Escape, `jk` o dejarlo; decisión pendiente, sin apuro.
- Ejercicios de la tanda: ninguno del libro; uno corto en el chat (`I`/`A` sobre Java). Figuras 4-6 no copiadas: cubierto igual (se ven en vivo).
- PRÓXIMO PASO: cap. 2, lo que sigue al párrafo de `I` y `A`

SESIÓN #09 — 2026-12-02 — o/O, gi y modo Visual (cap. 2: 2.1.1 y 2.2 completas; 80%)
- Regla minúscula/mayúscula: la mayúscula es "lo mismo pero MÁS GRANDE" (`i`→`I`) o "lo OPUESTO" (`o`→`O`).
- `o` abre una línea debajo y entra a Insert; `O`, arriba. Respetan la sangría (80% en Java).
- `gi` vuelve al último lugar donde escribiste y entra a Insert (20%).
- `g` = prefijo ("Go To mode" del autor); which-key muestra el menú si esperás.
- NOTA DEL PROFE: en tu versión la `i` del menú de `g` dice "Go to last insert", no "Move to the last insertion and INSERT".
- Modo Visual = seleccionar texto (`v`); el detalle va en el cap. 8.
- Ejercicios de la tanda: el "probá todos los comandos" del libro, hecho en el chat. Figura 7 no copiada: cubierto igual (se ve en vivo con `g`).
- PRÓXIMO PASO: cap. 2, 2.3 "Command Mode"

SESIÓN #10 — 2026-12-02 — Modo Command y resumen (cap. 2: 2.3 y 2.4 → CAP. 2 CERRADO; 80%)
- `:` abre el modo Command: comandos ex (heredados del editor ex). Se abrevian: `:w`, `:q`, `:q!`, `:wq`, `:x`.
- `:x` guarda solo si hubo cambios y sale; `:wq` guarda siempre. En la práctica: `:x`.
- `:e ruta` abre un archivo (20%: los pickers lo reemplazan en el cap. 4).
- NOTA DEL PROFE: el menú de `:` es de blink.cmp: aparece solo; `Tab`/`Shift-Tab` recorren, `Ctrl-y` acepta y sigue en Command, `Ctrl-e` cierra. Flecha Abajo no verificada.
- `Ctrl-y` = "yes": acepta autocompletado en Command y en Insert (el `sout` del ejercicio).
- `:help tema` (`:help gi`, `:help CTRL-R`): el manual está dentro del editor.
- Ejercicios: corto sobre `Ejercicio.java` (o/O/A/I/gi) corregido en el chat; nuevo flujo con registro automático de teclas. Figuras 8-10: cubierto igual.
- Kata del capítulo: k01-modos. PRÓXIMO PASO: cap. 3 desde el principio (movimientos)

SESIÓN #11 — 2026-12-02 — Flash: saltar a lo que ves (cap. 3 intro + 3.1 hasta "Move cursor to end of current line")
- Navegar es lo que más cambia en Vim: en Normal, todo el teclado se vuelve comandos de movimiento.
- `s` = flash (seek): `s` + letra que ves (+ la letra de al lado si hace falta) + etiqueta. Mirás, no contás.
- La etiqueta nunca es una letra que pueda seguir la búsqueda; `Esc` cancela. Funciona entre ventanas divididas.
- Debilidad: no salta bien al final de línea → flash al medio de la línea y después `A` (Insert) o `$` (sigue en Normal).
- NOTA DEL PROFE: verificado `s` = Flash y `S` = Flash Treesitter (LazyVim `plugins/editor.lua:38-39`). En Vim sin config, `s` borra un carácter.
- Adelanto: `rx` reemplaza un carácter (cap. 6). Figuras 11-13: cubierto igual (el texto las describe).
- Ejercicio corto: `Ejercicio.java` (flash, `A`, `$`). PRÓXIMO PASO: seguir el cap. 3 después de "Move cursor to end of current line".

SESIÓN #12 — 2026-12-02 — Scroll y modo z (cap. 3, 3.2 y 3.2.1 completas)
- Flash solo ve lo visible: para lo que está fuera de pantalla, scroll (o búsqueda, más adelante).
- `Ctrl-d`/`Ctrl-u`: media pantalla (el cursor queda en el mismo lugar de la ventana). Los del 80%.
- `Ctrl-f`/`Ctrl-b`: página entera, aceptan conteo (`5 Ctrl-f`). `Ctrl-y`/`Ctrl-e`: una línea, no mueven el cursor.
- `zt`/`zb`/`zz`: la línea del cursor arriba/abajo/al medio; se mueve la pantalla, NO el cursor. `zt0` = además columna 0.
- NOTA DEL PROFE: scroll animado (snacks), `scrolloff = 4`; `Ctrl-f`/`Ctrl-b` desplazan el hover del LSP si está abierto; `Ctrl-y` en Insert/`:` acepta autocompletado.
- `0` = columna 0 real (con sangría, el primer visible es `^`, llega después). Figura 14: cubierto igual.
- Ejercicio corto: `Ejercicio.java` (scroll + `zt`/`zz` + flash). PRÓXIMO PASO: cap. 3 desde 3.3.

SESIÓN #13 — 2026-12-02 — hjkl y conteos (cap. 3, 3.3 y 3.4 completas)
- Regla de oro: nada de flechas. `h`/`j`/`k`/`l` = izquierda/abajo/arriba/derecha.
- Más de 2 pulsaciones seguidas de `hjkl` = desperdicio: para distancias, conteo, búsqueda, flash o scroll.
- Conteo: dígitos antes del comando lo repiten (`15k`, `5l`). Es gramática: después se combina con operadores.
- Números relativos (LazyVim por defecto): cada línea muestra su distancia al cursor → leés y tecleás `5j`.
- `<Space>fc` abre un picker de archivos de la config; opciones en `lua/config/options.lua` (`vim.opt.relativenumber`, `vim.opt.number`).
- NOTA DEL PROFE: el usuario escribe en Dvorak (hjkl no quedan en la fila de inicio); no remapear. Recomendado dejar los relativos. Figura 15: cubierto igual.
- PRÓXIMO PASO: cap. 3 desde 3.5.

SESIÓN #14 — 2026-12-02 — f/t y palabras (cap. 3, 3.5 y 3.6 completas)
- `f`+carácter salta al siguiente; `F` hacia atrás. Conteo: `3fs`. Con flash, repetir: `f`/`F` o `;`/`,`.
- `t`/`T` (till): igual pero queda justo ANTES del carácter. Brilla con operadores (`dt)`, `ct;`).
- `w` inicio de la palabra siguiente, `e` final de palabra, `b` inicio hacia atrás; `ge` final de la anterior. Aceptan conteo (`3e`, `4ge`).
- "web": los movimientos más usados, porque casi toda edición cambia o borra palabras.
- NOTA DEL PROFE: en Vim pelado `f`/`t` solo buscan en la línea actual (flash los hace multilínea). La puntuación cuenta como palabra aparte (`W`/`E`/`B` saltan por espacios).
- PRÓXIMO PASO: cap. 3 desde 3.7.
- Ejercicio corto (f/t, palabras): bien; usó `ci)` y `ciw` antes de verlos. Pulir: `di)` si no va a escribir; `Fz` > `4b`.

SESIÓN #15 — 2026-12-02 — WORDs y destinos de línea (cap. 3, 3.7 y 3.8 completas)
- `W`/`B`/`E`/`gE`: igual que web pero la "palabra" (WORD) va de espacio a espacio; no frenan en la puntuación.
- camelCase y snake_case no se recorren por partes (nvim-spider, más adelante); mientras, `fD`, `t_`.
- `^` primer carácter no blanco; `0` columna cero; `$` último carácter. Te dejan en Normal (`I`/`A` hacen lo mismo pero entran a Insert).
- `0` es la única tecla numérica que es comando: un conteo no puede empezar en 0.
- `g_` último no blanco (contexto); alternativa: `$ge`/`$be`.
- NOTA DEL PROFE: en Java `^` gana a `0` por la sangría; `$` suele caer en el `;` o la `{`.
- PRÓXIMO PASO: cap. 3 desde 3.9.

SESIÓN #16 — 2026-12-02 — Saltar a líneas e historial de saltos (cap. 3, 3.9-3.11: CAPÍTULO 3 CERRADO)
- `NG` o `:N` van a la línea N; `G` solo va al final y `gg` al principio. `g` = "go to".
- `G`/`gg` son movimientos: se combinan con operadores (`dG`, `ygg`); `:N` no.
- `Ctrl-o` vuelve al lugar desde el que saltaste; `Ctrl-i` avanza (para la terminal es la misma tecla que `Tab`).
- Solo los saltos lejanos entran al historial (`G`, `gg`, `/`, `n`, flash `s`); `j`, `w`, `f` y `$` no entran.
- Caso Java: falta un import → `gg`, lo agregás, `Ctrl-o` y volvés al lugar aunque las líneas se hayan corrido.
- NOTA DEL PROFE: LazyVim usa `gd`/`gr` para el LSP (cap. 10).
- PRÁCTICAS CREADAS: kata k02 (ejercicios/k02-saltos/).
- PRÓXIMO PASO: cap. 4 desde el principio (abrir archivos y sistema de archivos).

SESIÓN #17 — 2026-12-03 — Selector de archivos (cap. 4, intro + 4.1 hasta el "Escape dos veces")
- `Space Space` abre el picker de archivos de la raíz del proyecto (snacks.nvim): entrada en modo Insert, lista y vista previa.
- Fuzzy search: las letras en orden, con huecos; smart case (una mayúscula vuelve todo sensible a mayúsculas).
- Un espacio en la entrada agrega otro filtro (`outline comp`); las palabras pueden superponerse.
- `Enter` abre; `Tab` marca varios; `Alt-s` = etiquetas flash; `Ctrl-d/u` lista, `Ctrl-f/b` vista previa; `Esc Esc` cierra.
- `:cd` cambia el directorio de trabajo y `:pwd` lo muestra.
- NOTA DEL PROFE: sin flechas, en el picker se usa `Ctrl-n`/`Ctrl-p` (o `Ctrl-j`/`Ctrl-k`). Todo lo demás está verificado en la config instalada.
- PRÁCTICAS CREADAS: ninguna.
- PRÓXIMO PASO: sigue el cap. 4 después del párrafo del "Escape dos veces".

SESIÓN #18 — 2026-12-03 — Root contra cwd (cap. 4, 4.2 completa: 4.2.1 y 4.2.2)
- `Space ff` = `Space Space` (Find Files, Root Dir); `Space fF` = Find Files (cwd).
- cwd = donde estaba la terminal al abrir nvim; `:cd` lo cambia, `:pwd` lo muestra, `:lcd` lo cambia solo para una ventana (contexto).
- Root = la "casa" del archivo actual. LazyVim la elige en orden: LSP, después `.git`, después cwd.
- Sirve con varios proyectos: abrís un archivo de otro proyecto y `Space Space` ya busca en ese.
- Trampa: una raíz anidada (Cypress, módulo Maven) encierra el picker → `Esc` + `Space fF`.
- NOTA DEL PROFE: la config no tiene todavía el LSP de Java (ni el extra `lang.java` ni `jdtls`); se activa en el cap. 10. En HeadFirst (sin `.git` ni `pom.xml`), root y cwd hoy coinciden.
- PRÁCTICAS CREADAS: ninguna.
- PRÓXIMO PASO: cap. 4, sección 4.3.

SESIÓN #19 — 2026-12-03 — Snacks Explorer (cap. 4, 4.3 completa)
- `Space e` abre o cierra el explorador de la raíz y `Space E` el del cwd (mismo par minúscula/mayúscula que `Space ff`/`fF`). Se cierra también con `q` o `Esc`.
- Es un picker disfrazado: `Enter`/`l` abre, `Tab` marca varios, `i` busca, `Alt-s`/`s` = flash, y anda todo lo del cap. 3 (`10j`, `Ctrl-d/u`).
- `<BS>` (Backspace) sube un directorio en el árbol.
- Archivos: `a` agrega (con `/` al final, carpeta), `r` renombra, `d` borra (pide confirmación), `y` + `p` copian, `m` mueve, `?` muestra la ayuda.
- NOTA DEL PROFE: verificado en LazyVim 16.0.1. `d` manda a la papelera del sistema; `y` guarda la ruta en el registro `+`; extras: `h` pliega, `c` copia con otro nombre, `H` ocultos, `I` ignorados.
- Nivel: segundo nivel. Para ABRIR archivos sigue mandando el picker; el explorador, para ver la estructura y crear, mover o renombrar.
- PRÁCTICAS CREADAS: ninguna (el cap. 4 sigue).
- PRÓXIMO PASO: cap. 4, sección 4.4.

SESIÓN #20 — 2026-12-03 — Mini.files y resumen (cap. 4, 4.4 y 4.5: CAP. 4 CERRADO)
- mini.files es un extra opcional (desactivado): se activa con `:LazyExtras`, `x` sobre `mini.files` y reiniciando nvim.
- `Space fm` lo abre en el directorio del archivo actual y `Space fM` en el cwd; no tiene opción de raíz (se arregla en el cap. 5).
- Columnas de Miller: `j`/`k` recorren, `l` entra a la carpeta (o abre el archivo sin cerrar el menú), `h` sale, `q` cierra.
- Se edita como texto: `o` crea, Insert renombra, `dd` borra, `yy` + `p` copian. Nada toca el disco hasta `=` y `y`.
- Resumen del cap. 4: tres maneras de abrir archivos (picker, explorer, mini.files). Para abrir, manda el picker.
- NOTA DEL PROFE: en esta máquina mini.files NO está instalado (`lazyvim.json` sin extras). El extra trae `g.` (ocultos), `gc` (cambiar el cwd) y le avisa al LSP de los renombres.
- PRÁCTICAS CREADAS: kata k03 (ejercicios/k03-archivos/).
- PRÓXIMO PASO: cap. 5 desde el principio.

SESIÓN #21 — 2026-12-03 — Categorías de plugins y Lazy Extras (cap. 5: intro, 5.1 y 5.2)
- Plugin = complemento que agrega funciones; lazy.nvim es el gestor (la "tienda") y LazyVim, la distribución armada encima.
- Tres categorías: preinstalados (Snacks, flash, which-key...), Lazy Extras (oficiales, se activan con una tecla) y de terceros (los configurás vos). Para Neovim son todos iguales.
- `:LazyExtras` (o `x` en el dashboard) muestra la lista; `x` sobre una línea activa o desactiva el extra. A veces hay que reiniciar nvim.
- Los extras activados quedan anotados en `~/.config/nvim/lazyvim.json`.
- NOTA DEL PROFE: el libro dice que instales todos los recomendados. Mejor activar cada uno cuando el libro llega a él (`yanky` cambia el pegado, `copilot` no hace falta) y `lang.java` en el cap. 10.
- Nivel: segundo nivel (base para entender la config; se domina en F3).
- PRÁCTICAS CREADAS: ninguna (el cap. 5 sigue).
- PRÓXIMO PASO: cap. 5, sección 5.3.

SESIÓN #22 — 2026-12-03 — Desactivar un plugin incorporado (cap. 5: 5.3)
- La config vive en `~/.config/nvim`. Se abre con `Space fc` (Find Config File) o con `c` en el dashboard.
- `init.lua` solo hace `require("config.lazy")`: no se toca. Lo tuyo va en archivos sueltos de `lua/plugins/`, que se cargan todos sin importar el nombre.
- Desactivar un plugin: `{ "dueño/repo", enabled = false }` dentro de la tabla que devuelve el archivo.
- Apagar UNA función de Snacks sin apagar Snacks: `opts = { explorer = { enabled = false } }`. Soltar un atajo: `keys = { { "<leader>e", false } }`.
- Sin `return` al principio, el archivo no entrega nada y el cambio no hace efecto, sin error.
- NOTA DEL PROFE: el `mini-files.lua` del usuario ya suelta `Space e/E` de Snacks, pero no apaga el explorer (sigue en `Space fe/fE`). `example.lua` está apagado con `if true then return {} end`.
- Nivel: segundo nivel. PRÁCTICAS CREADAS: ninguna (el cap. 5 sigue).
- PRÓXIMO PASO: cap. 5, sección 5.4.

SESIÓN #23 — 2026-12-03 — Dónde se definen los atajos (cap. 5: 5.4, primera parte)
- Tres lugares para atajos: `lua/config/keymaps.lua` (núcleo de Neovim/LazyVim), `keys` de la spec de un plugin (atajos globales para abrirlo) y `opts` del plugin (atajos que solo valen con el plugin abierto).
- Cada entrada de `keys`: tecla, `function() ... end` con lo que hace, y `desc` (lo que muestra which-key).
- `keys` se FUSIONA con los atajos del extra: suma lo nuevo y pisa solo lo repetido. No hay que copiar la config entera.
- Tabla de Lua: el primer elemento sin nombre (`"nvim-mini/mini.files"`) es posicional; `keys = {...}` es un campo con nombre.
- Costumbre del autor: prefijo `extend-` en los archivos que modifican defaults de LazyVim.
- NOTA DEL PROFE: el `mini-files.lua` del usuario ya es su versión del Listado 14, con otro reparto: `Space e` = raíz, `Space E` = cwd, `Space fm` = archivo actual (el del extra), y además cierra si ya está abierto.
- PRÁCTICAS CREADAS: ninguna. PRÓXIMO PASO: resto de la 5.4 (atajos por `opts`).

SESIÓN #24 — 2026-12-03 — Entrada de keys y opts de un plugin (cap. 5: 5.4.1 y 5.4.2)
- Entrada de `keys`: tecla y callback (posicionales) + `desc` (con nombre, lo muestra which-key).
- `<leader>` = prefijo configurable de los atajos propios; en LazyVim es `Space`. Teclas especiales entre `< >`. En `<leader>fm`, la `f` es el submenú file/find y la `m` la letra.
- Callback = `function() ... end` anónima: se ejecuta cada vez que apretás la tecla, no al cargar la config.
- `opts` también se fusiona con el de LazyVim, campo por campo. Para saber qué opciones hay: `:help nombre-del-plugin` + la config por defecto de LazyVim.
- `opts.mappings` de mini.files = atajos que valen ADENTRO de mini.files (`go_in`, `go_out`); `keys` = atajos globales para abrirlo.
- NOTA DEL PROFE: LazyVim pone `use_as_default_explorer = false`; con el Snacks explorer apagado en `disabled.lua`, conviene evaluar ponerlo en `true`. No cambiar `h`/`l` por flechas.
- PRÁCTICAS CREADAS: ninguna. PRÓXIMO PASO: lo que sigue a la 5.4.2.

SESIÓN #25 — 2026-12-03 — opts como función y plugins de terceros (cap. 5: 5.5, 5.6 y 5.7: CAP. 5 CERRADO)
- `opts = function(_, opts) ... end`: recibe las opts ya armadas por LazyVim y las MODIFICA. Sirve cuando hay que tocar una LISTA (pasar tu lista la pisaría entera).
- `_` = parámetro que se ignora (la spec). `table.insert(lista, 7, elem)` mete el botón en la posición 7 (después de Restore Session).
- Plugin de terceros: archivo nuevo en `lua/plugins/` con `{ "dueño/repo", opts = {...} }` y reiniciar. Lo que el README pase a `setup()` va en `opts`.
- `opts = {}` hace que lazy.nvim llame a `setup()` con los valores por defecto; sin opts ni config, muchos plugins no arrancan.
- `keys` no se le pasa al plugin: lo procesa lazy.nvim. `mode = { "n", "o", "x" }` = Normal, pendiente de operador, Visual. `"<cmd>...<CR>"` = acción escrita como comando.
- Plugins nuevos: buscar en rockerBOO/awesome-neovim (contexto).
- NOTA DEL PROFE: en LazyVim 16, `Space qs` = Restore Session y `Space qS` = Select Session (el libro dice `qs` para elegir). nvim-spider cambia `w`/`e`/`b`: no instalarlo hasta automatizar la gramática.
- Nivel: segundo nivel, sin kata (el cap. 5 es config, se domina en F3). PRÓXIMO PASO: cap. 6 desde el principio.

SESIÓN #26 — 2026-12-04 — el modelo verbo + movimiento y el verbo d (cap. 6: intro, 6.1, 6.1.1 y 6.2 completa)
- Movimiento (motion) = lleva el cursor a otro lugar (`w`, `f`, `s`, `hjkl`...). Se le antepone un conteo: `<count><motion>`.
- Verbo (verb; en la ayuda de Vim, operador/operator) + movimiento = actuar sobre el texto entre el cursor y donde caería el movimiento: `<verb><count><motion>`. Navegar = verbo vacío.
- Los conteos van antes del verbo, del movimiento o de los dos: `d3w` = `3dw`.
- `<count>i` / `a` / `I` / `A` repiten lo insertado (`80i*<Esc>`), pero no se combinan con verbos. Semilla: `i`/`a` después de un verbo = objetos de texto (`diw`, `ci(`).
- `d` = borrar: `dh`, `d3w`, `d^`, `d2fe` (incluye la e), `d2Ta` (no incluye la a), `d` + flash. Después de borrar se sigue en Normal.
- `d` sola queda esperando el movimiento (operator-pending), como pasó en la k03.
- Ejercicios de la tanda: ejercicio corto de `d` en el chat (Ejercicio.java).
- PRÁCTICAS CREADAS: ninguna (la kata va al cerrar el cap. 6). PRÓXIMO PASO: cap. 6 desde la 6.3.

SESIÓN #27 — 2026-12-04 — c, D/C, dd/cc, x, r, J y mayúsculas (cap. 6: 6.3 a 6.7 completas)
- `c` = `d` + entrar a Insert (`cw`, `ct;`). Trampa: `cw` no se lleva el espacio de después (actúa como `ce`).
- `D` = `d$`, `C` = `c$`. Hacia el principio no hay atajo: `d^` (conserva la sangría) o `d0` (columna 0).
- Verbo duplicado = la línea entera: `dd`, `cc` (conserva la sangría), `3dd` = `d3d`.
- `x` = `dl` (`5x`), `X` borra a la izquierda; `r` + letra reemplaza un carácter sin salir de Normal (`3rx` = 3 en total).
- `J` une la línea de abajo con un espacio (acepta conteo); `gJ` une sin tocar los espacios.
- `gU` / `gu` + movimiento: mayúsculas / minúsculas; `gUU` / `guu` = la línea; `~` invierte una letra y avanza (20%).
- NOTA DEL PROFE: en LazyVim, `s` es flash; en Vim puro `s` = `cl`.
- Ejercicios de la tanda: ejercicio corto en el chat (Ejercicio.java, 4 pasos). PRÓXIMO PASO: cap. 6 desde la 6.8.

SESIÓN #28 — 2026-12-04 — punto, macros, deshacer (cap. 6: 6.8 a 6.11 — CAPÍTULO 6 CERRADO)
- `.` repite el último CAMBIO (no movimientos). Fórmula: `*` o `/` + cambio con `c` + `n` `.` `n` `.`
- Conteo con punto REEMPLAZA el conteo original: tras `3dd`, `2.` borra 2 (no 6).
- Macro: `qq` (grabar en el registro `q`) … `q` (parar); `@q` reproduce, `@@` repite, `10@q` conteo. `qQ` agrega (mayúscula = append). No usar flash dentro de una macro.
- Macro sana: empieza en posición conocida (`^`) y termina parada para la siguiente vuelta (`j`).
- `u` deshace, `Ctrl-r` rehace; el historial tiene ramas y persiste entre sesiones (`undofile`).
- NOTA DEL PROFE: en LazyVim, `,` `.` `;` en Insert cortan el deshacer (el libro dice que `u` borra el párrafo entero: acá no). Undotree ya viene: `Space su` (picker de snacks).
- PRÁCTICAS CREADAS: kata k04 (verbos, punto y macros). PRÓXIMO PASO: cap. 7 (objetos de texto).

SESIÓN #29 — 2026-12-04 — oraciones, párrafos y saltos con corchetes (cap. 7: intro y 7.1 a 7.1.5)
- `{` / `}` = párrafo anterior/siguiente (línea en blanco); en Java, de bloque en bloque. Con verbo: `d}`. `(` / `)` = oraciones (contexto).
- `[(` `])` `[{` `]}` = saltar AFUERA (a la pareja sin cerrar); `[%` / `]%` = bordes de lo que me encierra. Son movimientos: `d]}`.
- `]]` / `[[` = siguiente/anterior referencia de la variable (necesita LSP); distinto de `*`, que busca la palabra.
- `]f` `]c` (+ mayúscula = final) = función / clase por treesitter; `]a` = parámetro; `[m` `]m` = métodos (Vim puro).
- `]d` diagnóstico, `]e` solo errores, `]w` advertencias, `]s` ortografía, `]t` TODO, `]h` hunk de git (`]H` último). Ninguno de estos acepta verbo.
- NOTA DEL PROFE: en `nvim -d`, `]c` / `]h` saltan a la siguiente diferencia (sirve para las katas). `[<` no existe en esta config. El "`S` para seek" del libro es `s` (flash); `S` = Flash Treesitter.
- PRÓXIMO PASO: cap. 7 desde la 7.2.

SESIÓN #30 — 2026-12-07 — objetos de texto (cap. 7: 7.2 a 7.2.5)
- Gramática: `<verbo><i/a><objeto>`. Tras un verbo estás en modo operador pendiente: `i` = inside (solo contenido), `a` = around (+ espacio, comillas o paréntesis).
- Regla: `c` con `i` (`ciw`, `ci"`, `ci(`), `d` con `a` (`daw`, `da(`, `dap`). El objeto no depende de dónde esté el cursor dentro.
- Textuales: `w` `W` `s` `p`. Comillas `"` `'` `` ` `` (atajo `q`); paréntesis `(` `[` `{` `<` (atajo `b`); `g` = archivo entero (`yig`).
- Conteo antes de `i`/`a`: `d2a{` = segundo nivel de llaves.
- Código (treesitter): `f` función, `c` clase, `o` bloque/bucle/if, `t` tag, `i` indentación. En la config además `a` argumento, `u` llamada, `e` CamelCase. Git: `ih` (no hay `ah`).
- `n` / `l` = siguiente / anterior objeto (mini.ai): `cin{`.
- Figura 28 (menú de `da`) no pegada: cubierta igual, se ve con `da` + esperar.
- PRÓXIMO PASO: cap. 7 desde lo que sigue a la 7.2.5.

SESIÓN #31 — 2026-12-07 — S, remoto y parejas que rodean (cap. 7: 7.3 a 7.5, CAPÍTULO CERRADO)
- `S` tras un verbo (flash treesitter) = etiquetas en pareja en cada objeto que rodea al cursor; elegís uno (`cS`, `dS`, `yS`). Sin `i`/`a`.
- `r` remoto: `drAth2w` = verbo, buscar, etiqueta, movimiento desde allá, y el cursor vuelve solo. `R` = lo mismo con parejas de `S`. (20%)
- mini.surround: `gsa` + objeto + carácter (agregar), `gsd` + carácter (borrar), `gsr` + viejo + nuevo (reemplazar), `gsh` resaltar. `(` con espacios, `)` sin. Conteo antes del verbo: `2gsd{`.
- NOTA DEL PROFE: mini.surround viene apagado (extra `coding.mini-surround`); activado el 2026-12-07 con `:LazyExtras` + `x`. Letras extra: `f` llamada, `q` comillas, `b` paréntesis/corchete/llave, `t` etiqueta, `?` a pedido.
- NOTA DEL PROFE: `%` fuera de una pareja busca hacia adelante en la línea (no "la que te encierra"); `gsf`/`gsF` son de mini.surround, no de mini.pairs.
- 7.4.7: cambiar `gs` por `;` (opcional, gusto del autor): una lista en `opts` se reemplaza entera.
- Kata k05 creada (objetos de texto en Java).
- PRÓXIMO PASO: cap. 8 (portapapeles, registros, modo visual).

SESIÓN #32 — 2026-12-07 — pegar, copiar y modo visual (cap. 8: intro a 8.3.2)
- Borrar = cortar: `clipboard = "unnamedplus"` (LazyVim) une el registro sin nombre con `+` (portapapeles del sistema). Verificado, con `wl-copy` en Wayland; por SSH no aplica.
- `p` / `P` pegan después / antes. El texto guardado es POR CARACTERES (`dw`, `diw`) o POR LÍNEAS (`dd`, `yy`, `V`): por líneas pega en línea nueva abajo / arriba. `ddp` intercambia líneas, `xp` letras.
- `Ctrl-r +` (o `Ctrl-r "`) pega sin salir de Insert. `y` = copiar, mismo verbo que `d`: `yiw`, `yi(`, `yy`, `Y` (= `y$` en Neovim). LazyVim resalta lo copiado.
- `yR<search><label>p`: copiar de otro lugar sin mover el cursor (20%).
- Visual: `v` caracteres, `V` líneas, `Ctrl-v` bloque. Verbo actúa al instante; `gv` vuelve a la última selección; `o` va al otro extremo.
- Regla: verbo primero si hay objeto/movimiento que lo diga (el `.` repite mejor); visual si no lo hay o para mirar antes (`vi(`).
- Bloque: `I`/`A` + texto + `Escape` escribe en todas las líneas; `Ctrl-v$` llega al final de cada línea (20%).
- Figura 32 (captura del bloque) no copiada: cubierta igual. PRÓXIMO PASO: cap. 8 desde lo que sigue a la 8.3.2.

SESIÓN #33 — 2026-12-07 — registros (cap. 8: 8.4 a 8.4.4)
- Registro = cajón con nombre. Gramática: `"` + registro + verbo + movimiento (`"ayiw`, `"ap`). Minúscula reemplaza, mayúscula agrega (`"Ay`). `a`-`z` no los toca nadie más.
- Ver registros: `"` y esperar (which-key), `Ctrl-r` en Insert, o `Space s"` (picker; Enter pega).
- `"_` agujero negro: `"_dd` borra sin pisar lo copiado. `"0` = lo último copiado con `y` (los borrados no lo tocan): `yiw` → `dd` → `"0p`. Los dos son 80%.
- `+` = portapapeles del sistema (unido al sin nombre por `unnamedplus`). NOTA DEL PROFE: en Linux `*` es la selección primaria (clic del medio), no idéntica a `+`. `Space fc` abre un picker de la config, no `options.lua` directo.
- `:let @b = @+` copia un registro a otro. `".` último texto insertado; `"%` nombre del archivo (`:let @+ = @%`). (20%)
- `"1`-`"9` pila de borrados. NOTA DEL PROFE: los borrados de menos de una línea van a `"-`, no a la pila (salvo `%`, `/`...). (20%)
- PRÓXIMO PASO: cap. 8 desde lo que sigue a la 8.4.4.

SESIÓN #34 — 2026-12-08 — grabaciones en registros y yanky (cap. 8: 8.5 a 8.7, CAPÍTULO 8 CERRADO)
- Una grabación vive en un registro con nombre: `qa`...`q` graba en `a`, `@a` reproduce, `qA` agrega. `qa` pisa lo copiado con `"ay` (mismo cajón).
- `@@` repite el último registro REPRODUCIDO; `Q` repite el último GRABADO.
- Editar una grabación: pegarla (`"ap`), corregirla como texto, volver a copiarla al registro (`"ayiw` / `0"ay$`), `@a`.
- Yanky (extra): `Space p` = picker del historial (100 entradas, incluye copias); `p` + `[y`/`]y` cicla lo pegado; `]p`/`[p` pegan en línea nueva con la sangría de la actual; `>p`/`<p` agregan/quitan sangría.
- NOTA DEL PROFE: yanky NO está activado en la config (decide el usuario si lo activa). Sin él, `]p`/`[p` son de Vim puro: ajustan sangría pero no fuerzan línea nueva.
- Ejercicio corto e33 (`"0p`, `"_dd`) cerrado: `"ay` no llena `"0`; los registros persisten entre sesiones (shada).
- PRÁCTICAS CREADAS: kata k06 (registros y visual).
- PRÓXIMO PASO: cap. 9 intro (buffers, ventanas, plegado).

SESIÓN #35 — 2026-12-08 — buffers (cap. 9: intro a 9.2.3)
- Términos de Vim: archivo (disco) ≠ buffer (abierto en memoria) ≠ ventana (marco que muestra un buffer) ≠ pestaña (mesa entera de ventanas). Servidor/cliente: contexto. Buffers son GLOBALES: cualquier ventana muestra cualquiera.
- NOTA DEL PROFE: bufferline está APAGADO en la config (como el autor): no hay barra arriba; `Space bl/br/bp/bP` no existen. `H`/`L`, `[b`/`]b` son del núcleo (`<cmd>bprevious/bnext`), y por ser `<cmd>` probablemente ignoran el conteo (el libro da a entender lo contrario).
- `` Space` `` (= `Space bb` = `:e #`): ir y volver al archivo alternativo. 80%.
- `Space ,` = picker de buffers abiertos (solo los abiertos, no todo el proyecto); `Ctrl-x` cierra el de abajo del cursor. Interfaz principal. 80%.
- Cerrar: `Space bd` (buffer, deja la ventana), `Space bD` (buffer + ventana), `Space bo` (todos menos este). Cerrar un buffer NO borra el archivo.
- Borrador: `Space .` abre notas por cwd que se guardan solas; `Space S` lista los de otros cwd. (20%)
- Figuras 33-36 (barra de bufferline y borrador) no pegadas: cubiertas igual (la barra no existe en la config).
- PRÓXIMO PASO: cap. 9 desde la 9.3 (ventanas).

SESIÓN #36 — 2026-12-09 — Ventanas (cap. 9, 9.3 a 9.3.7)
- Ventana (window) = marco dentro de nvim (panel/split), no la del sistema. `Space w` es espejo de `Ctrl-w`: todo es Vim nativo. 80%.
- Dividir: `Space wv` (al lado) / `Space ws` (abajo), o `Space |` / `Space -`. "Vertical" = la línea que divide. La nueva muestra el mismo buffer.
- Desde un picker: `Ctrl-v` / `Ctrl-s` abren el resultado en división. En mini.files: `Ctrl-w v` / `Ctrl-w s` (mayúscula cierra mini.files).
- Moverse: `Ctrl-h/j/k/l` (o `Space wh`...). smart-splits (paneles de terminal) = contexto, no instalado.
- Cerrar: `Space wd` = `wc` (nunca sale de nvim), `wq` (puede salir), `wo` (solo esta). El buffer queda vivo (`Space ,`; bufferline apagada).
- Tamaño: `Space w=` empareja; `Space w 10 >` / `+` / `-`; `Ctrl-flechas`; hydra `Space w Space` (Esc sale). 20%.
- NOTA DEL PROFE: en esta config `Space uz` = zoom y `Space uZ` = zen (al revés que el libro); `Space wm` también es zoom.
- Figuras 37-39 no pegadas: cubiertas igual. Ejercicios: k04 cerrada. PRÓXIMO PASO: cap. 9 desde la 9.4 (tabs).

SESIÓN #37 — 2026-12-09 — Pestañas, plegado y sesiones (cap. 9, 9.4 a 9.7) — CAPÍTULO 9 CERRADO
- Pestaña (tab) = disposición de ventanas, NO un archivo; los buffers son de todas. `Space Tab Tab` nueva, `Space Tab ]`/`[`, `Space Tab d`, `gt`/`gT`, `3gt` = ir A la 3. 20%.
- Sin bufferline: la barra nativa de pestañas aparece arriba solo con 2+ (`showtabline=1`). `Space wT` pasa la ventana a una pestaña.
- Plegado: `zc` cierra, `zo` abre, `za` alterna, `zR` abre todo, `zO` recursivo. TreeSitter decide; arranca todo abierto (`foldlevel=99`). 20%.
- Sesiones (persistence.nvim): se guardan al salir (`Space qq`), por carpeta. `s` en el dashboard o `Space qs` restaura; `Space qS` elige carpeta; `Space ql` la última; `Space qd` no guardar. 80% práctico.
- La sesión guarda qué estaba abierto y dónde, no el contenido.
- Figuras 40-43 no pegadas: cubiertas igual. Dudas #36: bien (`Space wd` deja el buffer; horizontal = línea que divide).
- PRÁCTICAS CREADAS: kata k07 (buffers y ventanas). PRÓXIMO PASO: cap. 10 (LSP) y armar `java-lab/`.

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
