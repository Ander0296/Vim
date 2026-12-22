# Checklist — Buscar y reemplazar con `:s` en Neovim

Recorrelo ANTES de apretar Enter en un `:s`. La vista previa en vivo
te muestra el resultado: usala para tachar cada punto.

## Antes de escribir

- [ ] ¿Es un símbolo de código (variable, método, clase)? → mejor el rename del LSP, que entiende el código. `:s` cambia TEXTO, también en comentarios y strings.
- [ ] ¿Es en varios archivos? → `Space sr` (grug-far), no `:s`.

## Al escribir el comando

- [ ] RANGO: ¿qué líneas? Nada = SOLO la línea del cursor (la trampa más común). `%` = todo el archivo. Selección con `V` + `:` = `'<,'>`.
- [ ] FLAG `g`: ¿puede aparecer dos veces en la misma línea? Sin `g` solo cambia la primera de cada línea.
- [ ] MAYÚSCULAS: con smartcase, patrón en minúsculas agarra también `Hola` y `HOLA`; con una mayúscula, solo esa forma exacta.
- [ ] ¿El texto aparece también donde NO lo querés cambiar? → agregá `c` y respondé `y`/`n` en cada uno.
- [ ] ¿El patrón tiene `/` (rutas)? → usá otro separador: `:s+viejo+nuevo+g`.
- [ ] ¿El patrón tiene `.` `*` `[` como caracteres literales? → escapalos: `\.` `\*` `\[` (son comodines de regex).

## Antes de Enter

- [ ] Mirá la vista previa: ¿cambia todo lo que querías y nada más?
- [ ] Si te olvidaste `%` o `g` después de Enter: `g&` repite la sustitución en todo el archivo con los mismos flags.

## En varios archivos (grug-far, `Space sr`)

- [ ] Commit ANTES: grug-far toca muchos archivos de golpe y `u` deshace solo el archivo donde estás.
- [ ] CARPETA: grug-far busca desde la carpeta de trabajo de nvim, no en el archivo que ves. ¿Dice `no matches` y el texto está a la vista? → mirá `:pwd` y escribí la carpeta correcta en `Paths:`.
- [ ] Files Filter: LazyVim lo pre-llena con la extensión del archivo actual (`*.java`). ¿Querés buscar en todos? → borralo.
- [ ] Regex de ripgrep: `(...)` y `$1`, NO `\(...\)` y `\1`.
- [ ] `Esc` a Normal, revisá la vista previa: lo que no querés cambiar, `dd` sobre esa línea.
- [ ] ¿Sacaste o editaste líneas de la vista previa? → aplicá con `\s`. `\r` las ignora y reemplaza TODO lo que coincide.

## En varias líneas (`:g`, `:norm`)

- [ ] ¿Las líneas están seguidas? → rango + `:norm` (`V` + `:'<,'>norm! A;`). ¿Salteadas pero tienen algo en común? → `:g/patrón/norm! ...`.
- [ ] Usá `norm!` con `!`: sin él se usan tus atajos de LazyVim (`s` = flash) y el resultado cambia.
- [ ] ¿Necesitás salir de Insert en medio? → `Ctrl-v Esc` (se ve `^[`). Al final no hace falta.
- [ ] ¿Salió mal? → `u` deshace todo de una; `:<Up>` (o `q:`) para corregir el comando.

## Trampas conocidas

| Querés | Escribís |
| --- | --- |
| Todo el archivo, todas las apariciones | `:%s/viejo/nuevo/g` |
| La palabra bajo el cursor, sin escribirla | `*` y después `:%s//nuevo/g` |
| Reusar todo lo que coincidió | `\0` o `&` en el reemplazo |
| Reusar un pedazo | `\(...\)` en el patrón, `\1` en el reemplazo (en ripgrep/grug-far: `(...)` y `$1`) |
| Un `&` literal en el reemplazo | `\&` |
| Borrar las líneas que tienen X | `:g/X/d` |
| Borrar las líneas que NO tienen X | `:v/X/d` (o `:g!/X/d`) |
| Agregar `;` al final de las líneas seleccionadas | `V` ... `:'<,'>norm! A;` |
