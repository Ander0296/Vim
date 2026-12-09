# EJERCICIOS — Neovim + LazyVim

Este archivo guarda SOLO lo VIVO (se lee entero al inicio de cada
sesión, así que se mantiene corto a propósito):
- prácticas [ ] pendientes y [~] en curso
- repasos programados todavía no cumplidos
- la lista CONCEPTOS DOMINADOS

Todo lo CERRADO (prácticas [x] completadas con su corrección, repasos
ya cumplidos) lo mueve Claude a EJERCICIOS-ARCHIVO.md, que viaja por
git y NO se lee al inicio: solo consulta puntual.

Los ejercicios cortos van EN EL CHAT y no se registran acá. Acá solo
entran las KATAS (una por capítulo práctico): kNN de texto, y desde el
cap. 10 jNN sobre `java-lab/`. Cada una tiene su carpeta de arranque en
ejercicios/ (la crea Claude: README.md con enunciado + prompt de
entrega, trabajo.txt y objetivo.txt; nada de solución). Se prueba con
`nvim -d trabajo.txt objetivo.txt` (cero diferencias).

Estados: [ ] pendiente  [~] en curso  [x] completada (fecha)
Corrección escrita en archivo: MÁXIMO 3 líneas. El detalle va al chat.

FORMATOS (referencia para Claude — copiar y llenar):

KATA kNN — [tema] (cap. X) — [ ] pendiente
Arranque: ejercicios/kNN-nombre/ | Si te trabás: Sesión #Y de GUIA.md

KATA JAVA jNN — [tema] (cap. X) — [ ] pendiente
Arranque: ejercicios/jNN-nombre/ | Si te trabás: Sesión #Y de GUIA.md

REPASO — KATA kNN (rX) — programado: AAAA-MM-DD — [ ] pendiente
Arranque: ejercicios/repasos/... (desde cero, sin mirar el original)

# ============================================================
# PRÁCTICAS ABIERTAS
# ============================================================

KATA k04 — Verbos, punto y macros (cap. 6) — [~] en curso (2026-12-08)
Arranque: ejercicios/k04-verbos-y-repetir/ | Si te trabás: Sesiones #26-#28 de GUIA.md
Avance: partes 1 y 2 guardadas y = objetivo (log visto: `/cant` + `ciw` + `.n.n.n.n.nn.`, saltó getCantidad bien). Falta la parte 3 (macro de frutas), mañana desde el otro PC: el log de allá solo tendrá la parte 3.
Surround: `gsa2i"f` + `productos.add⏎`. En el otro PC, si el dotfiles trae `extend-mini-surround.lua`, surround está en `;;` (borrarlo).
Nota: el README dice probar con `nvim -d` ANTES de entregar; no hacerlo (borra teclas.log). Compara Claude en /entrega.

KATA k05 — Objetos de texto (cap. 7) — [ ] pendiente
Arranque: ejercicios/k05-objetos-de-texto/ | Si te trabás: Sesiones #30-#31 de GUIA.md

KATA k06 — Registros y modo visual (cap. 8) — [ ] pendiente
Arranque: ejercicios/k06-registros/ | Si te trabás: Sesiones #32-#34 de GUIA.md

# ============================================================
# REPASOS PROGRAMADOS (solo de lo que salió MAL: UNO a ~3 días)
# ============================================================

(vacío por ahora)

# ============================================================
# CONCEPTOS DOMINADOS (entra un concepto SÓLIDO en dos /examen distintos)
# ============================================================

- (vacío por ahora)
