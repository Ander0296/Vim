# GUÍA: Neovim + LazyVim — "LazyVim for Ambitious Developers" (Dusty Phillips)

No asume conocimiento previo — la mantiene Claude Code sesión a
sesión. Cada sesión cubre una tanda del material (tamaño según formato:
~2-4 secciones del libro, copiadas como texto), explicada
en español y conectada con práctica hecha a mano.
Prácticas: ver EJERCICIOS.md.

## INICIO RÁPIDO

- Último punto estudiado: cap. 15 hasta la 15.9.1; el usuario DIFIRIÓ git (repaso + resto del cap. 15 en PENDIENTES.md), por ahora solo lazygit (`Space gg`). Cap. 16 (IA, contexto) cerrado. Cap. 17 (debug) CERRADO. La próxima tanda arranca en el cap. 18 (Neotest), desde el principio. java-lab/ armado (tienda, sin Maven); jdtls + dap listos. Falta crear la kata j01 (caps. 10-12).
- Última tanda: Sesión #56 (2026-12-15, en la sesión de Claude vim-s36)
- PRÓXIMA SESIÓN: `/rename vim-s37`
  (el nombre de la sesión de Claude sale SIEMPRE de esta línea, no se
  calcula: es un contador distinto al de las tandas, porque una sesión
  de Claude puede cubrir 2-3 tandas. Claude la actualiza al cerrar.)
- Prácticas pendientes: k08, j02 — esta línea lista SOLO lo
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

============================================================
(ACÁ VAN LAS SESIONES — Claude agrega la SESIÓN #01 en la primera
clase y sigue numerando hacia abajo, una sección por sesión, usando
el formato CORTO de referencia del final del archivo. Cuando este
archivo supere ~500 líneas, Claude mueve las sesiones viejas a
GUIA-ARCHIVO.md — ver la regla en CLAUDE.md.)
============================================================

(Sesiones #01-#25, caps. 1-5: movidas a GUIA-ARCHIVO.md.)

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
