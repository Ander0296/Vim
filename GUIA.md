# GUÍA: Neovim + LazyVim — "LazyVim for Ambitious Developers" (Dusty Phillips)

No asume conocimiento previo — la mantiene Claude Code sesión a
sesión. Cada sesión cubre una tanda del material (tamaño según formato:
~2-4 secciones del libro, copiadas como texto), explicada
en español y conectada con práctica hecha a mano.
Prácticas: ver EJERCICIOS.md.

## INICIO RÁPIDO

- Último punto estudiado: LIBRO TERMINADO (cap. 20, 2026-12-22), salvo lo DIFERIDO por el usuario en PENDIENTES.md: git (cap. 15, solo usa lazygit `Space gg`) y tests (cap. 18, no sabe testing). F1 sigue ABIERTA: faltan j02, crear j01 (caps. 10-12), lo diferido y la prueba de victoria de RUTA.md. java-lab/ armado (tienda, sin Maven); jdtls + dap listos.
- Última tanda: Sesión #60 (2026-12-22, en la sesión de Claude vim-s39)
- PRÓXIMA SESIÓN: `/rename vim-s42`
  (el nombre de la sesión de Claude sale SIEMPRE de esta línea, no se
  calcula: es un contador distinto al de las tandas, porque una sesión
  de Claude puede cubrir 2-3 tandas. Claude la actualiza al cerrar.)
- Prácticas pendientes: j02 (en curso, sigue la Parte 2) — esta línea lista SOLO lo
  pendiente (nombres, sin historial); estados completos, fechas y
  repasos viven en EJERCICIOS.md (fuente de verdad). Pedido del usuario sin hacer: revisar los atajos con `Space sk`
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
| language server | servidor de lenguaje | Programa aparte que entiende el código del proyecto y responde a nvim |
| linter | analizador | Herramienta que marca errores de estilo o posibles bugs sin ejecutar |
| health check | chequeo de salud | `:checkhealth`: informe de qué está bien instalado y qué no |
| diagnostic | diagnóstico | Aviso del LSP sobre un problema del código (hint, warning o error) |
| quick fix list | lista de arreglo rápido | Lista de lugares (archivo + línea) que se recorre con ]q / [q |
| severity | gravedad | Qué tan grave es un diagnóstico: hint < info < warning < error |
| code action | acción de código | Corrección o transformación que ofrece el LSP en el cursor (Space ca) |
| source action | acción de fuente | Acción sobre el archivo entero: organizar imports, generar métodos (Space cA) |
| formatter | formateador | Herramienta que acomoda la forma del código sin cambiar lo que hace |
| format on save | formatear al guardar | Cada :w reacomoda el archivo; se apaga con Space uf |
| go to definition | ir a la definición | Saltar a donde se define lo que está bajo el cursor (gd) |
| references | referencias | Todos los lugares donde se usa un símbolo (gr) |
| call site | lugar de la llamada | La línea donde se llama a una función o método |
| hover | ayuda flotante | Firma y documentación de lo que está bajo el cursor (K) |
| symbol | símbolo | Algo con nombre en el código: clase, método, campo... |
| workspace symbols | símbolos del proyecto | Buscar símbolos en todo el proyecto, no solo el archivo (Space sS) |
| symbols outline | esquema de símbolos | Árbol con la estructura del archivo (Space cs) |
| context (treesitter-context) | contexto | Líneas fijas arriba con la clase y el método donde estás |
| mark | marca | Señalador de una línea: `ma` la pone, `'a` salta |
| global mark | marca global | Marca con mayúscula, accesible desde cualquier archivo |
| gutter / sign column | margen / columna de signos | Columna izquierda donde aparecen marcas, errores y cambios de git |
| regular expression (regex) | expresión regular | Un molde de texto con comodines (`.` = cualquier carácter) |
| match | coincidencia | Cada lugar del texto que encaja con lo buscado |
| wrap (search) | dar la vuelta | Al llegar al final, la búsqueda sigue desde arriba |
| very nomagic (`\V`) | nada mágico | Todo lo que sigue se busca literal, sin comodines |
| grep / live grep | buscar texto con regex / en vivo | Viene de `g/re/p`; "live" = resultados mientras escribís |
| ripgrep (`rg`) | — | El buscador rápido que usa `Space /`; regex estilo Java, no Vim |
| codebase | código del proyecto | Todos los archivos de código de un proyecto |
| substitute (`:s`) | sustituir | Comando ex de buscar y reemplazar: `:s/patrón/reemplazo/flags` |
| range | rango | Qué líneas toca un comando ex, escrito antes del comando (`%`, `'<,'>`, `3,8`) |
| flag | bandera, opción | Letra al final de `:s` que cambia su comportamiento (`g`, `c`, `i`) |
| capture | captura | Pedazo del patrón entre `\(` y `\)` que se reusa en el reemplazo con `\1` |
| toggle | alternar, interruptor | La misma tecla prende y apaga (`gc` comenta y descomenta) |
| indent / dedent | aumentar / reducir la sangría | `>>` y `<<`; en Insert, `Ctrl-t` y `Ctrl-d` |
| reflow | reacomodar texto | Volver a cortar las líneas a un ancho fijo (`gw`) |
| STDIN / STDOUT | entrada / salida estándar | Por dónde un programa recibe texto y por dónde lo devuelve |
| no-op | operación nula | Algo que no cambia nada (`gccgcc`) |
| snippet | fragmento de código | Plantilla que se escribe sola y deja campos para completar |
| boilerplate | código repetitivo | Lo que se escribe siempre igual para arrancar |
| tab stop | parada de tabulación | Campo de un snippet al que se llega con `Tab` |
| placeholder | contenido provisorio | Texto de relleno que se sobrescribe |
| source control | control de versiones | Guardar el historial de un proyecto (git) |
| stage / staged | preparar / preparado | Elegir qué cambios entran en el próximo commit |
| untracked | sin seguimiento | Archivo nuevo que git todavía no conoce |
| foreground (`fg`) | primer plano | Traer de vuelta un programa suspendido con `Ctrl-z` |
| pull request (PR) | pedido de integración | Pedir que revisen e integren los cambios de una rama |
| hunk | pedazo | Bloque de líneas cambiadas seguidas; la unidad del stage parcial |
| unstage | sacar de stage | El cambio sigue en el archivo, pero ya no entra en el próximo commit |
| blame | culpar | Qué commit (y quién) cambió por última vez una línea |
| diff mode | modo diff | Dos versiones lado a lado, con las diferencias resaltadas |
| diff put / diff obtain | poner / obtener del diff | `dp` manda lo mío al otro lado; `do` trae lo del otro lado acá |
| LLM (large language model) | modelo de lenguaje grande | El "cerebro" detrás de Claude, GPT, Gemini |
| agentic | agéntico | La IA decide y ejecuta acciones (leer, correr, editar), no solo responde |
| wrapper | envoltorio | Algo que solo abre otra herramienta adentro, sin cambiarla |
| breakpoint | punto de interrupción | Línea donde el programa se congela antes de ejecutarla |
| step over / into / out | pasar por encima / entrar / salir | Avanzar una línea, meterse en el método llamado, o volver a quien llamó |
| call stack | pila de llamadas | Los métodos abiertos uno encima del otro; arriba, donde estás |
| watch expression | expresión vigilada | Expresión que el depurador recalcula en cada pausa |
| launch / attach | lanzar / conectarse | Arrancar el programa desde el depurador, o enchufarse a uno que ya corre |
| remote debugging | depuración remota | Depurar un programa que corre en otro lado (servidor, contenedor) por un puerto |
| highlight group | grupo de resaltado | Nombre con un color asignado; el tema es la lista de esos colores |
| autocommand (autocmd) | autocomando | "Cuando pase X, hacé Y": acción atada a un evento del editor |
| in place | en el lugar | Modificar la misma tabla recibida, sin crear otra |

============================================================
(ACÁ VAN LAS SESIONES — Claude agrega la SESIÓN #01 en la primera
clase y sigue numerando hacia abajo, una sección por sesión, usando
el formato CORTO de referencia del final del archivo. Cuando este
archivo supere ~500 líneas, Claude mueve las sesiones viejas a
GUIA-ARCHIVO.md — ver la regla en CLAUDE.md.)
============================================================

(Sesiones #01-#37, caps. 1-9: movidas a GUIA-ARCHIVO.md.)

SESIÓN #38 — 2026-12-09 — LSP, Mason y diagnóstico (cap. 10: intro, 10.1 a 10.3)
- LSP = programa aparte que "entiende" el proyecto (para Java: jdtls); nvim le pregunta. TreeSitter = forma del archivo (`daf`, `S`); LSP = significado del proyecto. 80%.
- Extras `lang.*`: traen LSP + plugins; ya está `lang.java` (jdtls + nvim-jdtls).
- Mason (`Space cm`): tienda de herramientas (LSP, formateadores, linters). `i` instala, `U` actualiza todo, `g?` ayuda. 20%.
- Escalera de diagnóstico: `Space n` (historial de avisos) / `Space sn a·l` → `Space cl` (Lsp Info) → `:lsp restart` → `:LazyHealth` → `:checkhealth mason`. 2º nivel.
- NOTA DEL PROFE: Mason no tiene `java-debug-adapter` ni `java-test`: el extra java solo los pide si está activo `dap.core` (no lo está). Se activa al armar `java-lab/`.
- NOTA DEL PROFE: errata `:chechealth` → `:checkhealth`; `:lsp restart` es de nvim 0.12 (antes `:LspRestart`).
- Figura 44 no pegada: cubierta igual. Ejercicios: k05 cerrada (diff limpio).
- PRÓXIMO PASO: cap. 10 desde lo que sigue a la Figura 44.

SESIÓN #39 — 2026-12-09 — Diagnósticos, Trouble y Quick Fix (cap. 10: 10.4 a 10.4.2)
- Diagnóstico = aviso del LSP: subrayado + texto virtual (no es parte del archivo). Gravedad: hint → info → warning → error. 80%.
- `]d`/`]w`/`]e` saltan (todos/advertencias/errores); `Space cd` abre la ventana con el mensaje completo; se va al mover el cursor. 80%.
- Quick Fix = lista de lugares (archivo + línea) que escribió alguien: el LSP, una búsqueda o un picker. `[q`/`]q` la recorren entre archivos. Trouble = lo mismo, más lindo. 80%.
- NOTA DEL PROFE: en tu config es AL REVÉS que el libro: `Space xx` = diagnósticos de todo el proyecto, `Space xX` = solo el buffer.
- `[t`/`]t` = saltar entre `TODO:`; `Space xt`/`xT` = TODOs en Trouble. Location List (`Space xl`) = contexto.
- Desde un picker: `Tab` marca, `Ctrl-q` → Quick Fix, `Alt-t` → Trouble (snacks, verificado). 80% con grep y referencias.
- Figuras 45-47 no pegadas: cubiertas igual. PRÓXIMO PASO: cap. 10 desde lo que sigue a la 10.4.2.

SESIÓN #40 — 2026-12-09 — Acciones de código, linting y formateo (cap. 10: 10.5 a 10.9, CAP. 10 CERRADO)
- Acción de código = arreglo que ofrece el LSP en el cursor: `]d` al error → `Space ca` → elegir → Enter. También en Visual. 80%.
- Java (jdtls): importar clase, quitar import, crear variable/campo, generar getters/constructor/toString. `Space cA` = acciones del archivo entero.
- NOTA DEL PROFE: extra java (verificado): `Space co` organiza imports; `Space cxv`/`cxc`/`cxm` extraen variable/constante/método.
- Linting = nvim-lint; sus avisos son diagnósticos como los del LSP. En tu config no hay linter para Java: todo viene de jdtls. 20%.
- Formateo = conform.nvim. Sin formateador de Java → `lsp_format = "fallback"`: formatea jdtls. Formatear al guardar ACTIVO; `Space cf` a mano; `Space uf` lo apaga (todos) y `Space uF` (solo este archivo). 80%.
- Dudas: preguntas bien, salvo confundir `Space cF` (formatea código incrustado) con apagar el formateo (`Space uf`/`uF`): corregido.
- LSP sin extra: Mason + `opts.servers = { nombre = {} }` en nvim-lspconfig (`filetypes` para ampliar). Java no lo necesita. Contexto.
- Ejercicios de la tanda: ninguno del material. PRÁCTICAS CREADAS: ninguna (j01 propuesta).
- PRÓXIMO PASO: cap. 11 desde el principio.

SESIÓN #41 — 2026-12-09 — Ir a definición/referencias, ayuda y símbolos (cap. 11: intro a 11.5)
- `gd` salta a la definición (en Java, también al código del JDK); `Ctrl-o` vuelve, `Ctrl-i` avanza. Primos: `gI` implementación, `gy` tipo, `gD` declaración. 80%.
- `gr` = referencias en un picker; `Alt-t` (o `Ctrl-q`) las vuelca a Trouble (o a la Quick Fix) para recorrerlas una por una; `Tab` elige cuáles. `Space sR` retoma el último picker. 80%.
- `K` = hover: firma + Javadoc; `K K` entra a la ventanita (sale con `q`); en Insert `Ctrl-k` = ayuda de firma.
- `Space ss` = símbolos del archivo, `Space sS` = del proyecto (jdtls lo soporta bien, incluye el JDK). NOTA DEL PROFE: en Java el truco del libro "function" es `meth` (el tipo se llama Method); `meth total` filtra por los dos términos.
- `Space cs` = esquema de símbolos en Trouble (barra derecha, se pliega con `zc/zo/zM/zR`); se llega rápido con flash (`s` + letras).
- Figuras 48-49 no copiadas: cubierto igual (solo muestran el picker y la barra de Trouble).
- Ejercicios de la tanda: ejercicio corto en el chat sobre java-lab (gd, K, gr + Alt-t, Space ss). PRÁCTICAS CREADAS: ninguna.
- PRÓXIMO PASO: cap. 11 desde la sección que sigue a la 11.5.

SESIÓN #42 — 2026-12-09 — Contexto y marcas (cap. 11: 11.6 a 11.8, CAP. 11 CERRADO)
- Extra `ui.treesitter-context`: fija arriba la clase y la firma del método donde está el cursor; `Space ut` lo apaga. NOTA DEL PROFE: activado por el usuario el mismo día (dotfiles e447bf6).
- Marcas: `ma` pone la marca `a` (local, por archivo); `mA` mayúscula = global, salta desde cualquier archivo con `'A`. `'a` va a la línea; `` `a `` a la columna exacta. 80%.
- `'` solo abre el menú de marcas (which-key); `Space sm` las busca en un picker. Se borran con `:delm a` (`:delm!` = todas las minúsculas).
- Marcas del sistema: `'.` último cambio, `'<` / `'>` principio y fin de la última selección (por eso `:'<,'>`). Las marcas sirven como rango: `:'a,'bw archivo`.
- Las numeradas (0-9) son de los últimos cierres de nvim: poco útiles; mejor `Space qs`.
- Figuras 50-52 no copiadas: cubierto igual (las describe el texto).
- Ejercicios de la tanda: ejercicio corto de marcas en el chat (java-lab). PRÁCTICAS CREADAS: ninguna (j01 se amplía con el cap. 11, se crea al cerrar k06).
- PRÓXIMO PASO: cap. 12 desde el principio.

SESIÓN #43 — 2026-12-10 — Buscar en el archivo, mayúsculas y regex (cap. 12: intro a 12.3)
- `/` busca en TODO el archivo (flash `s` solo ve la pantalla); Enter salta al primer resultado después del cursor; `?` busca hacia atrás. 80%.
- `n` siempre baja y `N` siempre sube (LazyVim; Vim puro repetía la dirección de `?`). Aceptan conteo (`3n`); `Esc` apaga el resaltado. `/` es un movimiento: `d/return`.
- Smartcase (verificado: `ignorecase` + `smartcase`): todo minúscula ignora mayúsculas; con alguna mayúscula las distingue. `\C` fuerza distinguir, `\c` fuerza ignorar.
- Regex de Vim: `.` cualquier carácter (`\.` punto literal), `*` cero o más, `\+` uno o más, `\=` opcional, `\S` no-espacio. Más barras que en Java/PCRE. `\V` = todo literal.
- NOTA DEL PROFE: errata del libro en 12.2: dice que `\C` pasa a "ignorar mayúsculas"; es al revés, las distingue.
- Figura 53 no copiada: cubierto igual (la describe el texto).
- PRÁCTICAS CREADAS: ninguna (el cap. 12 sigue).
- PRÓXIMO PASO: cap. 12 desde la 12.4.

SESIÓN #44 — 2026-12-10 — Buscar en el proyecto (cap. 12: 12.4 y 12.5, CAP. 12 CERRADO)
- `Space /` = live grep en la raíz del proyecto: picker con resultados a la izquierda y vista previa a la derecha; busca mientras escribís. 80%.
- Usa ripgrep (`rg`, 15.2 instalado). Su regex es la "normal" (Java/PCRE), NO la de Vim: `+` y `?` sin barra. Smartcase igual (`--smart-case`, verificado).
- En live grep el espacio es literal (no filtra por partes); `Alt-s` etiqueta resultados, `Alt-t` → Trouble y `Ctrl-q` → Quick Fix, recorrer con `]q` / `[q`.
- NOTA DEL PROFE: `Space sw` busca en el proyecto la palabra bajo el cursor (o la selección); `Space sG` busca en el cwd. Verificado en la config.
- `Space /` busca TEXTO (comentarios, strings); `gr` busca usos REALES de un símbolo (LSP). Cada uno para lo suyo.
- Figura 54 no copiada: cubierto igual.
- PRÁCTICAS CREADAS: ninguna; la búsqueda entra en la j01 (caps. 10-12), que se crea al cerrar k06 (tope de deuda).
- PRÓXIMO PASO: cap. 13 (reemplazar) desde el principio.

SESIÓN #45 — 2026-12-10 — rip-substitute (cap. 13: intro y 13.1)
- El cap. 13 arranca con rip-substitute: un diálogo de buscar y reemplazar "como el de cualquier editor", en `g/`. Segundo nivel: el 80% del capítulo es `:s`.
- NOTA DEL PROFE: NO está instalado (no es un Extra). Para tenerlo hay que crear a mano `lua/plugins/rip-substitute.lua` con el Listado 31.
- Dos campos (Search/Replace) que se recorren con `j`/`k` en modo Normal; `Enter` (Normal) o `Ctrl-Enter` (Insert) aplica; `R` abre la regex en regex101; flechas = historial.
- Usa la regex de ripgrep (la "normal"), no la de Vim. Grupos con paréntesis, reusados con `$1`, `$2` (ej.: `ba(r|z|n)` → `foo$1`). El libro dice "brace" (llave): es paréntesis.
- Alcance según la selección: nada = palabra bajo el cursor, archivo entero; `V` = solo esas líneas; `v` = lo seleccionado se vuelve la búsqueda.
- NOTA DEL PROFE: el reemplazo en todo el proyecto ya viene en LazyVim: grug-far, `Space sr` (verificado).
- Figuras 55-56 no copiadas: cubierto igual (la 56 reconstruida en la traducción).
- PRÓXIMO PASO: cap. 13, desde la sección que sigue a la 13.1 (`:s`).

SESIÓN #46 — 2026-12-10 — `:s`: rangos, flags y atajos (cap. 13: 13.2 a 13.2.3)
- `:s/patrón/reemplazo/` sin más = SOLO la línea del cursor y SOLO la primera aparición. La fórmula de todos los días: `:%s/viejo/nuevo/g`. 80%.
- Rango (entre `:` y `s`): nada = línea actual · `%` = todo el archivo · `'<,'>` = selección visual (lo escribe Vim al apretar `:`) · `3,8` inclusivo · `,/patrón/` hasta la línea que coincida · marcas `'a`. Extra del profe: `.,$` y `.,+3`.
- Flags al final: `g` = todas por línea · `c` = confirmar (`y`/`n`/`a`/`q`/`l`) · `i`/`I` = forzar ignorar o respetar mayúsculas.
- NOTA DEL PROFE: verificado que LazyVim tiene `inccommand = "nosplit"` (vista previa en vivo), `ignorecase` Y `smartcase`: patrón con mayúscula = distingue; casi nunca hace falta `i`.
- Atajos: patrón vacío `:s//nuevo/` reusa la última búsqueda (combo `*` → `:%s//nuevo/g`); `:s` solo repite (sin rango ni flags): `:%sg`. NOTA DEL PROFE: `&` (línea) y `g&` (todo el archivo, mismos flags) en Normal.
- Reemplazo: `\0` (o `&`) = todo lo que coincidió; `\(...\)` + `\1` = un pedazo. En ripgrep (rip-substitute, grug-far) es `(...)` + `$1`.
- Separador alternativo para rutas: `:s+/a/b/+/c/d/+`. El libro mezcla `:s` y `%s` en ese ejemplo (no son equivalentes).
- Figuras 57-64 no copiadas: cubierto igual (63 y 64 reconstruidas en la traducción). La tanda terminó en "your guess would be correct!" (13.2.3).
- PRÓXIMO PASO: cap. 13, desde lo que sigue a "your guess would be correct!" en la 13.2.3 (o la sección siguiente).

SESIÓN #47 — 2026-12-11 — grug-far y text-case (cap. 13: 13.3 a 13.4.1)
- Grug-far (`Space sr`) = buscar y reemplazar en todo el proyecto, ya viene en LazyVim. Interfaz sobre ripgrep: regex `(...)`/`$1`, campo Files Filter con globs. 80%.
- Commit ANTES de usarlo: `u` deshace archivo por archivo, no todo de una.
- `\` = localleader (atajos que valen solo en ese buffer). Verificado: `\r` reemplazar · `\s` sincronizar ediciones hechas en la vista previa · `\t` historial · `\q` a quickfix · `Enter` ir al archivo · `g?` ayuda. `dd` en la vista previa excluye esa coincidencia SOLO para `\s`: `\r` re-busca y reemplaza todo (verificado en el README de grug-far).
- NOTA DEL PROFE: LazyVim pre-llena Files Filter con la extensión del archivo actual (`*.java`): borrarlo para buscar en todo.
- text-case.nvim: cambiar la "forma" de una palabra (`ga` + case; `gao` + movimiento) y `:Subs/foo_bar/fizz_buzz` que respeta FooBar/fooBar/FOO_BAR. NO instalado (Listado 33 a mano). Segundo nivel.
- Vocabulario de cases: snake_case, camelCase (variables/métodos Java), PascalCase (clases), CONSTANT_CASE (constantes), kebab-case. Nativo: `~`, `gU`/`gu` + movimiento.
- Figuras 65-67 no copiadas: cubierto igual. Sin hueco entre 13.2.3 y 13.3 (verificado en la web).
- PRÓXIMO PASO: cap. 13, desde la 13.5 (Multiple Cursor Mode).
- DECISIÓN (2026-12-11): text-case NO se instala ni se estudia (contexto). Corrección: `\r` de grug-far ignora la vista previa; `dd`/ediciones solo valen con `\s`.

SESIÓN #48 — 2026-12-11 — `:norm`, `q:` y `:g` (cap. 13: 13.5 a 13.10). CAPÍTULO 13 CERRADO
- NOTA DEL PROFE: el multicursor (`Q`, `1Q`, `q=`, `Ctrl-l`, `gQ`) es de NVIM 0.13; en tu 0.12.6 NO existe. `Q` repite la última macro y `gQ` entra al modo Ex (salir con `:vi`). NO aplicar el keymap de `Ctrl-l` del libro. Contexto.
- Rango delante de casi cualquier comando ex: `:'<,'>w archivo` guarda solo esas líneas (`>> archivo` agrega).
- `:norm` = teclas de modo Normal en cada línea del rango, con el cursor al principio de cada una: `:'<,'>norm A;`. Dentro, Esc se escribe `Ctrl-v Esc` (se ve `^[`); el último no hace falta. NOTA DEL PROFE: `:norm!` ignora tus atajos (en LazyVim `s` es flash). Error → `u` deshace todo y `:<Up>` lo trae de vuelta.
- `q:` (o `Ctrl-f` desde `:`) = historial de comandos editable con todo Vim; `Enter` ejecuta la línea; se cierra con `Ctrl-c` o `:q`. `q/` = historial de búsquedas. NOTA DEL PROFE: `Space wq` no existe en LazyVim. Segundo nivel.
- Macro + rango: `:'<,'>norm @q`; `Ctrl-r q` pega el registro en la línea de comandos.
- `:g/patrón/comando` = en cada línea que coincide; `:g!` o `:v` = en las que NO. 80%: `:g/patrón/d`, `:v/patrón/d`. También `:g/^f/s/ba[rt]/glib` y `:g/patrón/norm A x`. Distinto de `:,/foo/s...` (rango hasta foo).
- Figuras 68, 70 y 71 reconstruidas en la traducción (cubierto igual); la 69 no hacía falta.
- PRÓXIMO PASO: cap. 14 desde el principio.

SESIÓN #49 — 2026-12-11 — comentar, `xp` y `Ctrl-a` (cap. 14: intro a 14.4.1)
- 80%: `gc` es un operador más: `gcc` línea, `3gcc` tres líneas, `gcap` párrafo, `V`...`gc`; `gco`/`gcO` agregan un comentario abajo/arriba. `gc5j` = 6 líneas, `5gcc` = 5.
- `gc` alterna; una selección mixta queda con comentario doble, y otro `gc` la devuelve igual (verificado).
- `xp` da vuelta dos letras; `dwwP` mueve una palabra. NOTA DEL PROFE: `daWwp` deja mal los espacios (probado).
- `Ctrl-a` suma y `Ctrl-x` resta; acepta conteo y salta al próximo número de la línea. Trampa: en `b-1` el guion cuenta como signo (da `b0`).
- En Visual, `Ctrl-a` suma lo mismo a cada línea; `g Ctrl-a` suma en escalera (lista 1 a 10: `o1.<Esc>9.V'[g<Ctrl-a>`). NOTA DEL PROFE: el libro tiene una `i` de más en esa receta y dice "decrement" por "increment".
- `:helpgrep texto` busca dentro de la ayuda. Contexto: `g Ctrl-g` (contar palabras).
- DECISIÓN (2026-12-11): el usuario INSTALÓ el extra `editor.dial`: `Ctrl-a` también cambia `true`/`false` y `&&`/`||` en Java.
- Ejercicio corto (private, 100, pasos 1-2-3, comentar): completo, ruta muy buena.
- Figura 72 no copiada: cubierto igual.
- PRÓXIMO PASO: cap. 14, desde la 14.5 (Changing Indentation).

SESIÓN #50 — 2026-12-11 — sangría, `gw`, `!` y atajos de Insert (cap. 14: 14.5 a 14.10)
- 80%: `>`, `<` y `=` son verbos: `>>`, `>ap`, `=ap`. `2>>` = 2 líneas UN nivel. Para varios niveles: `V` y `>` repetido (NOTA DEL PROFE: LazyVim conserva la selección, gana a `v5>`).
- `=` arregla solo la sangría; guardar pasa el formateador completo. En Java un nivel = 4 espacios (`after/ftplugin/java.lua`).
- `gw` corta texto a lo ancho: para prosa y comentarios largos (`gww`). Sobre código Java UNE líneas (verificado): `u`.
- `V` + `!comando` pasa la selección por un programa y la reemplaza: `!sort`, `!jq`. Comando mal escrito = el error reemplaza tu texto: `u`.
- Insert: `Ctrl-r +` pega el portapapeles, `Ctrl-r "` lo último copiado, `Ctrl-u` borra lo escrito (dos veces: también lo anterior), `Ctrl-a` repite la última inserción (en Normal suma).
- Contexto: ortografía (`Space us`, `]s`, `z=`; apagada en tu config, en inglés) y abreviaturas (`:iabbr`, se disparan con `Ctrl-]`).
- NOTA DEL PROFE: el Listado 47 tiene un backtick de más; el 49 necesita `iabbr <buffer>` para valer solo en ese tipo de archivo.
- Ejercicio corto (ordenar imports, sangría, pegar en Insert): completo; usó `Space cf` en vez de `=`.
- PRÓXIMO PASO: cap. 14, desde la 14.11 (Snippets) hasta la 14.12 (cierra el capítulo).

SESIÓN #51 — 2026-12-12 — snippets (cap. 14: 14.11 a 14.12). CAPÍTULO 14 CERRADO
- 80%: snippet = plantilla con campos. Escribís el prefijo, `Ctrl-y` acepta (config propia; `Enter` solo baja de línea), `Tab` / `Shift-Tab` mueve entre campos, `Esc` lo corta.
- Llegar al último campo (`$0`) TERMINA el snippet: ahí `Shift-Tab` ya no vuelve (verificado con `ifelse`, el `else` es `$0`).
- En un campo estás en modo Select: lo que escribís reemplaza lo resaltado. Un valor repetido se cambia en todos lados a la vez.
- Java (verificado): `main`, `sysout`, `fori`, `foreach`, `ctor`, `ifelse`, `private_field`, `public_method`. Los repetidos del menú vienen del LSP y de friendly-snippets: gana el primero (LSP).
- Segundo nivel: snippets propios en `~/.config/nvim/snippets/` (`package.json` + `java.json`); `$1`, `${2:texto}`, `$0` = cursor final. La carpeta no existe todavía.
- NOTA DEL PROFE: nvim-snippets ya no se usa (lo hace `vim.snippet`); a Select también se entra con `gh`; el prefijo del ejemplo es `<scri`, no `<scr`.
- Figuras 73 y 74 no copiadas: cubierto igual.
- Ejercicio corto (Conteo.java con `main`, `fori`, `sysout`): opcional, sin hacer (día de solo tandas).
- PRÁCTICAS CREADAS: k08 (caps. 13 y 14).
- PRÓXIMO PASO: cap. 15 (control de versiones) desde el principio.

SESIÓN #52 — 2026-12-12 — terminal y estado de git (cap. 15: intro a 15.4)
- Base explicada: repo, commit (foto), stage (elegir qué entra en la foto), untracked, diff, rama. Recorrido: editar → stage → commit.
- 80%: `Space gs` lista lo cambiado desde el último commit. Columna izquierda = preparado (staged), derecha = sin preparar. `M` modificado, `A` nuevo preparado, `D` borrado, `?` sin seguimiento. `Tab` prepara o saca el archivo.
- NOTA DEL PROFE: en ese picker `Ctrl-r` es restore: descarta los cambios del archivo.
- 80%: `Ctrl-/` abre y esconde la terminal (raíz del proyecto); `Esc Esc` rápido pasa a Normal (para copiar un error), `i` vuelve.
- `Ctrl-z` suspende nvim (parece que se cerró); `fg` lo trae de vuelta.
- Otros: `Space gl` historial, `Space gf` historial del archivo, `Space gb` quién cambió la línea, `Space gd` cambios por pedazos. `Enter` en historial o ramas = checkout.
- Contexto: GitHub (`Space gi`/`gp`); `gh` instalado, sin sesión iniciada.
- Figuras 75 a 78 no copiadas: cubierto igual.
- PRÓXIMO PASO: cap. 15, desde la 15.5.

SESIÓN #53 — 2026-12-15 — stage por pedazos y modo diff (cap. 15: 15.5 a 15.9.1)
- 80%: menú `Space gh` (hunks). `ghs` hace stage del pedazo (en visual, solo de las líneas elegidas), `ghS` del archivo; `ghr`/`ghR` descartan el pedazo o el archivo (destructivo, `u` lo salva). Mayúscula = más grande.
- NOTA DEL PROFE: `ghu` deshace el ÚLTIMO pedazo que pasaste a stage en esta sesión de nvim (es una pila) y está obsoleto; lo moderno es `ghs` otra vez sobre un pedazo que ya está en stage.
- Info: `ghb` muestra el commit completo de la línea (popup; `Space gb` es el picker con toda su historia), `ghB` hace blame del archivo entero, `ghp` previsualiza el pedazo inline.
- Modo diff: `nvim -d a b`; `ghd` compara el archivo contra el index (lo que falta pasar a stage), `ghD` contra el último commit. `:diffoff` lo apaga, `zo` abre los pliegues.
- En diff: la izquierda es el index y se edita la derecha. `]c`/`[c` saltan entre cambios (fuera del diff, `]c` va a la próxima clase); `dp` pone, `do` obtiene; `:diffget`/`:diffput` admiten rangos.
- NOTA DEL PROFE: el libro usa `[c` para ir hacia ABAJO; es `]c`. En tu config, `]h` dentro del diff llama a `]c`.
- Contexto: lazygit (`Space gg`, tu preferido), git-spice, diffview.nvim y el listado 53 (copiar `gh` a `Space h`, opcional).
- Figuras 79 a 82 no copiadas: cubierto igual. Ejercicio de diff y preguntas: no se hicieron.
- DECISIÓN DEL USUARIO: git queda para más adelante (repaso de 15.1-15.9.1 + resto del cap. 15 diferidos, ver PENDIENTES.md). PRÓXIMO PASO: cap. 16 desde el principio.

SESIÓN #54 — 2026-12-15 — IA en LazyVim (cap. 16 completo). CAPÍTULO 16 CERRADO — todo CONTEXTO
- El autor no usa IA dentro de LazyVim: corre Claude Code en una terminal aparte y no usa autocompletado con IA (tipea rápido).
- Sidekick (extra `ai.sidekick`): abre una CLI de IA en una terminal de nvim (`Space aa`, manda archivo/selección/cursor con `Space af`/`av`/`at`) + NES de Copilot (`Tab` salta y acepta).
- Copilot Chat: chat en un buffer de nvim; `#` contexto, `>` pegajoso, `$` modelo, `/` prompts, `@` herramientas (pide permiso). Choca con Sidekick.
- Avante no anda; Code Companion es bueno pero sin extra; codeium, supermaven y tabnine, viejos.
- NOTA DEL PROFE: `ai.claudecode` (websocket con la CLI, menú `Space a`: `ac`, `ab`, `as`, `aa`/`ad`) existe, pero NO está activado en esta config; ningún extra de IA lo está.
- NOTA DEL PROFE: "como se describió más arriba" (extra `ai.copilot`) es un resto de la 1.ª edición; no falta nada.
- Figuras 87 a 89 no copiadas: cubierto igual. Sin kata (capítulo de contexto), sin tarjetas Anki.
- PRÓXIMO PASO: cap. 17 (debuggers) desde el principio.

SESIÓN #55 — 2026-12-15 — Depuración con DAP (cap. 17: intro, 17.1 y 17.2 incluida)
- DAP (Debug Adapter Protocol, protocolo de adaptadores de depuración) es al depurador lo que el LSP es al compilador: un idioma común; cada lenguaje trae su adaptador. En LazyVim: extra `dap.core` + el `lang.*`.
- Breakpoint `Space db`; condicional `Space dB`; arrancar/continuar `Space dc`; con argumentos `Space da`; repetir la última configuración `Space dl`.
- Paso a paso: `Space dO` pasa por encima (over), `Space di` entra al método (into), `Space do` sale a quien llamó (out).
- La interfaz (`Space du` la muestra/esconde): locals, breakpoints, call stack, watches (`i` para agregar una expresión), consola. En locals, `e` edita una variable en vivo. El valor aparece también al lado del código (virtual text).
- NOTA DEL PROFE: verificado en `dap/core.lua`, todo coincide. Extras: `Space dt` terminar, `Space dC` correr hasta el cursor, `Space de` evaluar. En Java el adaptador se engancha cuando jdtls terminó de cargar; `Space dc` ofrece las clases con `main`.
- Figuras 90-96 (capturas de la interfaz) no copiadas: cubierto igual, se ven en vivo.
- Ejercicios de la tanda: ejercicio corto en el chat sobre `java-lab/` (breakpoint en `Main`, entrar a `buscar`, watch).
- PRÓXIMO PASO: cap. 17 desde la sección que sigue a la 17.2.
- NOTA DEL PROFE (misma sesión de Claude, config): en `~/.config/nvim/lua/plugins/dap.lua` la interfaz no se cierra al terminar; `Space dc` guarda todo antes; `switchbuf = "usetab,split"`; sin la opción "Remote"; el cursor va a la consola al arrancar (`Scanner`), `Space dT` vuelve a ella; la consola queda viva al terminar (copiar con `ggyG`). `jdtls.lua` sin Lombok. `Space dl` solo repite si ya depuraste en esta apertura de nvim.

SESIÓN #56 — 2026-12-15 — Depuración remota y resumen (cap. 17.3 a 17.5: CAPÍTULO 17 CERRADO)
- Lanzar (launch) vs. conectarse (attach): en remoto el programa ya corre en un servidor o contenedor y el depurador se conecta por un puerto.
- Ejemplo con Go + Podman + delve, `substitutePath` traduce la ruta local a la del contenedor (`/app`). CONTEXTO.
- En Java es la opción "Debug (Attach) - Remote" (puerto 5005) que se sacó de la config; se vuelve a poner si algún día se depura Java en un servidor.
- Chrome: `chrome-debug-adapter` desde Mason, sin config extra (JavaScript). CONTEXTO.
- Resumen del autor: los depuradores son simples cuando andan, pero la config pelea. NOTA DEL PROFE: las teclas y conceptos sí son transferibles.
- PRÁCTICAS CREADAS: kata j02 (depurar la tienda, cap. 17).
- PRÓXIMO PASO: cap. 18 (Neotest) desde el principio; en Java necesita JUnit, que se explica desde cero.

SESIÓN #57 — 2026-12-15 — Pruebas con Neotest (cap. 18: intro a 18.5)
- Neotest: ejecutor genérico de tests (extra `test.core`, NO activado). `Space tt` archivo, `tr` el más cercano, `to`/`tO` salida, `ts` resumen (marcas `m`/`R`), `tw` vigilancia, `td` depurar el test; fallas a Trouble y `]q`/`[q`.
- NOTA DEL PROFE: en Java NO se usa Neotest. El extra `lang.java` trae su propio ejecutor (nvim-jdtls + `java-test` de Mason, instalado): `Space tt` = tests de la clase, `Space tr` = el test más cercano, `Space tT` = elegir un test. Corre dentro de dap: un `Space db` en el test se respeta.
- 18.5: agregar un adaptador = spec que suma `opts.adapters` a neotest (mismo patrón que `dap.lua`). Contexto.
- Errata del libro: en 18.4 dice "Capítulo 18" por el depurador; es el 17.
- Ejercicios de la tanda: ninguno (falta JUnit para tests de Java).
- PRÁCTICAS CREADAS: ninguna (kata de tests diferida hasta saber JUnit, ver PENDIENTES.md).
- PRÓXIMO PASO: lo que sigue a la 18.5 (resumen del cap. 18, si lo hay) y después cap. 19.
- (2026-12-16: el usuario DIFIRIÓ el cap. 18 completo sin leer esta tanda; ver PENDIENTES.md.)

SESIÓN #58 — 2026-12-16 — Configuración de plugins (cap. 19: intro a 19.4.3)
- Todo `.lua` de `lua/plugins` devuelve una tabla: un spec (empieza con `"usuario/repo"`) o una lista de specs (empieza con `{`). Tuyos: `nvim-spider.lua` uno, `dap.lua` varios.
- Cascada: el mismo plugin puede especificarse varias veces y Lazy.nvim combina `opts` y `keys` (así pisás los valores por defecto de LazyVim en `flash.lua`/`blink.lua`).
- Spec: `dir`/`url` si no está en GitHub; `branch`/`tag`/`commit`/`version` para fijar versión. Todo en lazy.folke.io/spec.
- Ciclo de vida: `build` al instalar/actualizar, `init` al arrancar (caro, evitarlo), `config` al cargar el plugin. Base: carga diferida (lazy loading) y `lazy = false`.
- `config` por defecto llama a `require("x").setup(opts)`: un `setup({...})` de README se porta a `opts = {...}`.
- Solo corre UNA `config` (la última): reemplaza entera la de LazyVim. Caso real: el `config` de nvim-dap-ui en `dap.lua` repite setup + listener de apertura y omite los de cierre.
- Ejercicios de la tanda: ninguno (segundo nivel, sin kata). Dudas: ninguna.
- (2026-12-22: lectura cerrada; el usuario la toma como CONTEXTO, sin preguntas ni profundizar.)
- PRÓXIMO PASO: lo que sigue a la 19.4.3 (19.4.4 o 19.5).

SESIÓN #59 — 2026-12-22 — Opciones, temas, carga diferida y autocomandos (cap. 19: 19.5 a 19.12, CAPÍTULO CERRADO)
- `opts` como función (`function(_, opts)`): recibe la tabla ya armada y la modifica en el lugar; sirve para insertar en el medio o borrar claves.
- Opciones del editor: `:set x=v` dura la sesión; `vim.opt.x = v` en `options.lua` queda fijo. `vim.g` son variables globales (las leen los plugins); `vim.opt_local`, solo el buffer/ventana.
- Tema: `Space ub` fondo claro/oscuro, `Space uC` picker (temporal); fijo con `colorscheme` en las `opts` de `LazyVim/LazyVim`. El suyo: tokyonight-moon transparente.
- Carga diferida: `keys`, `ft`, `cmd`, `event`. Plugin que no anda: probar primero `lazy = false`.
- Por tipo de archivo: `nvim_create_autocmd` en `autocmds.lua`, o más simple `after/ftplugin/java.lua` (ya lo usa). Por proyecto: `.lazy.lua` en su raíz, va último y gana.
- NOTA DEL PROFE: el `pattern = "\*.svx"` del libro da error en nvim 0.12 (`invalid escape sequence`); es `"*.svx"`, un patrón de archivo y no una regex.
- Ejercicios de la tanda: ninguno (contexto/segundo nivel, sin kata). Dudas: ninguna.
- (2026-12-22: lectura cerrada como CONTEXTO, sin preguntas.)
- PRÓXIMO PASO: cap. 20 desde el principio (cierre del libro) y después el cierre de F1.

SESIÓN #60 — 2026-12-22 — Adónde ir ahora (cap. 20 completo, FIN DEL LIBRO; contexto)
- Ayuda interna: `:help tema`; `Ctrl-]` (o `K`) sigue el enlace, `Ctrl-o` vuelve, `gO` índice; `Space sh` busca en la ayuda y `Space sk` en los atajos.
- lazyvim.org: cada plugin tiene la pestaña Options (los `opts` por defecto) y Full Spec (todo el spec). Se usa en F3.
- Reproducción mínima (minimal repro): `nvim -u repro.lua`; para descartar la config propia, `nvim --clean`.
- Plugins nuevos: primero `:LazyExtras`, después Awesome Neovim o neovimcraft. Dotfiles ajenos: no copiar lo que no se pueda explicar.
- GUIs (Neovide, Vimr, Goneovim): no hacen falta, usa kitty.
- Ejercicios de la tanda: ninguno (contexto, sin kata). Dudas: ninguna.
- (2026-12-22: lectura cerrada; comprensión bien: `Space sk` para un atajo olvidado.)
- PRÓXIMO PASO: cierre de F1: `/examen`, k08, j02, crear j01 y saldar lo diferido (git, tests).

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
