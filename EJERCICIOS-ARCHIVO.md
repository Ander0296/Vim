# EJERCICIOS — ARCHIVO (prácticas cerradas; consulta puntual)

KATA k01 — modos e inserción: i/a/I/A/o/O, :x (cap. 2) — [x] completada (2026-12-02)
Arranque: ejercicios/k01-modos/ | Bien: O, A, I directos y precisos. Mal: a; por A; (anduvo de casualidad) y se escapó un ; (2º intento: 4kA;).
Por qué: escribir la línea entera de un tirón evita olvidos; en .txt no hay sangría de Java (desde k02, archivos .java).

KATA k02 — moverse y saltar: NG, gg, Ctrl-o, f/t, w, $ (cap. 3) — [x] cerrada (2026-12-03), 3 de 4
Arranque: ejercicios/k02-saltos/ | Bien: 24GA; y 32Gfox, saltos directos con NG. Mal: falta el import (línea 10) y "0" se borró con 3 <BS>.
Por qué: el import falló por el enunciado (el error apuntaba a la 39 y el arreglo iba en la 10); sin repaso. Mejor: f"x;x.

KATA k03 — abrir y manejar archivos: picker Space fF, mini.files (cap. 4) — [x] completada (2026-12-04)
Arranque: ejercicios/k03-archivos/ | Bien: 9/9 (diff -w limpio); 4jo, flash+x para la e y la s sobrantes, mini.files desde la carpeta del archivo (hjl).
Mal: nada de fondo; sobró un <Tab> tras o y un d suelto en mini.files. La sangría de 2 espacios la puso el autoformato de jdtls (shiftwidth=2), no el usuario.

KATA k04 — verbos, punto y macros: ciw + ., surround, qf...q @f (cap. 6) — [x] completada (2026-12-09)
Arranque: ejercicios/k04-verbos-y-repetir/ | Bien: partes 1-2 con `/cant` + `ciw` + `.n.`; parte 3 (2.º intento) macro sana `qf^dt"gsaa"f...q`, diff limpio.
Mal: la `j` quedó fuera de la macro (5 `j@f` a mano en vez de `5@f`); `.` tras `@f` repite solo el último cambio. 1.er intento sin macro (`gs` + timeout).

KATA k05 — objetos de texto: ci", dao, daf, flash como movimiento (cap. 7) — [x] completada (2026-12-09)
Arranque: ejercicios/k05-objetos-de-texto/ | Bien: 5/5, diff limpio (solo sobra una línea en blanco, permitida); `ci"`, `dao` (el if) y `daf` (el método), con flash para llegar.
Mejorable: el parámetro y el return se hicieron con `d`/`c` + flash (`s`), que dependen de la etiqueta; más gramatical: `daa` (argumento con su coma) y `ct;`. Sin repaso.

KATA k06 — registros y modo visual: Ctrl-v I, "a/"b, ]p/[p (cap. 8) — [x] completada (2026-12-11)
Arranque: ejercicios/k06-registros/ | Bien: 4/4, diff limpio; `Ctrl-v`+`I` para los `private`, `:g/TODO borrar/d`, borró antes de copiar (no pisó el unnamed), `"add`/`"bdd` + `"a]p`/`"b]p`/`[p` con sangría justa.
Mejorable: la parte 2 necesitó las ubicaciones exactas (el enunciado no las daba: falla del profe). Repetir un pegado se puede con `.` en vez de `"b]p` de nuevo. Sin repaso.

KATA k07 — buffers y ventanas: split, flash entre ventanas, registros con nombre (cap. 9) — [x] completada (2026-12-12)
Arranque: ejercicios/k07-ventanas/ | Bien: diff limpio; 4 precios en "p "q "z "f con `"pyf5`, `yaf` + flash entre ventanas y `V`+`p` sobre el TODO (el borrado no pisó lo copiado).
Mal: cerró la ventana con `Space wd`, pero el buffer Precios.java siguió abierto (faltó borrar el buffer). Mejorable: `v3l` + `hh` a ojo; `via` no cuenta. Sin repaso.

KATA k08 — editar en masa: :g, g Ctrl-a, :s con rango, gc (caps. 13 y 14) — [x] completada (2026-12-22)
Arranque: ejercicios/k08-editar-en-masa/ | Bien: 4/4, diff limpio; `:g/DEBUG /d`, `V`+`g Ctrl-a`, `vif` + `:s/.../g` (el rango salió del objeto de texto), `V4jgc`.
Mal: `unid.` sin escapar (va `unid\.`; anduvo porque no había otra palabra con `unid`; el checklist ya lo cubría). 1.er intento con grug-far en otra carpeta. Sin repaso.
