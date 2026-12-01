---
description: Pasar mis borradores del vault de Vim (Obsidian) a notas ordenadas
argument-hint: [opcional: ruta de un borrador; sin nada = toda la Bandeja]
---
Procesá mis borradores del vault `~/Documents/Vim`: $ARGUMENTS
(Si no nombro ninguno, procesá TODO lo que haya en `00 Bandeja/`.)

Aplicá la regla "Vault de Obsidian" de CLAUDE.md, en orden:
1. Leé SOLO los borradores, `Inicio.md` y las notas existentes que necesites
   para no duplicar (buscalas con rg por nombre y alias).
2. Corregí el contenido de Vim/LazyVim (verificando contra mi config
   instalada si hace falta) y la ortografía.
3. Dividí: una idea por nota. Si la idea ya tiene nota, completala.
4. Escribí cada nota con `90 Plantillas/Concepto.md` en
   `10 Conceptos/NN Tema/` (tema nuevo = carpeta + sección en `Inicio.md`).
5. Enlazá: `Relacionado` de cada nota + su línea en `Inicio.md`. Si un tema
   pasa de ~7 notas, armá su mapa en `20 Mapas/`.
6. Borrá el borrador procesado de la Bandeja.
7. En el CHAT: qué estaba mal en mi borrador y por qué (una línea por
   error) y la lista de notas creadas o tocadas. Cerrá con el bloque `▶ SIGUE`.
