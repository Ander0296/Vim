# Kata k08 — Editar en masa (caps. 13 y 14)

Dejá `trabajo.java` igual a `objetivo.java`. Única regla: sin flechas ni mouse.

Son 4 cambios. Cada uno toca muchas líneas: antes de arrancar, pensá
cómo hacerlo UNA vez para todas, en lugar de línea por línea.

1. Las líneas que imprimen `DEBUG` desaparecen de todo el archivo.
2. Los ocho códigos valen 100. Tienen que quedar en escalera: 101, 102,
   103... hasta 108.
3. En `imprimirLargo()`, cada `unid.` pasa a ser `unidades` (aparece dos
   veces por línea). En `imprimirCorto()` NO se toca: ahí queda `unid.`.
4. El método `imprimirViejo()` queda comentado entero, las 5 líneas, con `//`.

Ojo en el punto 3: ¿qué significa el punto `.` en un patrón de búsqueda?

Si te trabás: revisá en GUIA.md las Sesiones #46 (punto 3), #48 (punto 1)
y #49 (puntos 2 y 4).
Checklist: `ToDo/sustituir.md`.

## Cómo se prueba y se entrega

No hace falta que lo compares vos: Claude compara `trabajo.java` contra
`objetivo.java` y lee tus teclas de `teclas.log`.

Abrilo con:

```
nvim /home/ander/Proyectos/Vim/ejercicios/k08-editar-en-masa/trabajo.java
```

Guardá, salí y copiá el prompt de abajo en Claude **antes de abrir nvim
otra vez** (abrir nvim borra la grabación).

## Prompt de entrega

```
/entrega k08 — Editar en masa — ejercicios/k08-editar-en-masa/
```
