# Kata k06 — Registros y modo visual (cap. 8)

Dejá `trabajo.txt` igual a `objetivo.txt`. Única regla: sin flechas ni mouse.

Qué hay que lograr:

1. Los cuatro campos de arriba llevan `    private ` adelante (4 espacios + `private `).
2. Las dos líneas sueltas del final (`validar(n);` y `guardar();`) desaparecen
   de ahí y aparecen, bien sangradas, en los lugares que muestra el objetivo.
3. `LOG.info("entrada");` aparece al principio de los tres métodos.
4. Todas las líneas `// TODO borrar` desaparecen.

Pensá antes de arrancar: hay texto que vas a pegar varias veces mientras
borrás otras cosas en el medio. ¿Dónde lo guardás para que nada lo pise?

Si te trabás: revisá las Sesiones #32, #33 y #34 de GUIA.md.

## Cómo se prueba y se entrega

No hace falta que lo compares vos: Claude compara `trabajo.txt` contra
`objetivo.txt` y lee tus teclas de `teclas.log`.

Abrilo con:

```
nvim /home/ander/Proyectos/Vim/ejercicios/k06-registros/trabajo.txt
```

Apenas salgas de nvim, copiá el prompt de abajo en Claude **antes de
abrir nvim otra vez** (abrir nvim borra la grabación).

## Prompt de entrega

```
/entrega k06 — Registros y modo visual — ejercicios/k06-registros/
```
