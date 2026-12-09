# Kata k07 — Buffers y ventanas (cap. 9)

Dejá `trabajo.java` igual a `objetivo.java`. Única regla: sin flechas ni mouse.

Los datos que faltan NO están en `trabajo.java`: están en `Precios.java`
(misma carpeta). `Precios.java` se consulta, no se edita.

Qué hay que lograr:

1. Mientras trabajás, `Precios.java` tiene que estar a la vista AL LADO
   de `trabajo.java` (las dos ventanas a la vez, no una tapando a la otra).
2. Los cuatro `0.00` de `imprimir()` pasan a tener el precio de cada
   producto, sacado de `Precios.java`.
3. La línea `// TODO: ...` desaparece y en su lugar queda el método
   `formatear` completo, copiado de `Precios.java` (las 4 líneas, con su
   sangría).
4. Al terminar queda UNA sola ventana, la de `trabajo.java`, y
   `Precios.java` ya no está entre los buffers abiertos. Guardá y salí.

Pensá antes de arrancar: en el punto 3 copiás algo en una ventana y
borrás algo en la otra. ¿En qué orden, o en qué registro, para que el
borrado no te pise lo copiado?

Si te trabás: revisá las Sesiones #35, #36 y #37 de GUIA.md
(y la #33 para los registros).

## Cómo se prueba y se entrega

No hace falta que lo compares vos: Claude compara `trabajo.java` contra
`objetivo.java` y lee tus teclas de `teclas.log` (ahí se ven también las
ventanas y los buffers).

Abrilo con:

```
nvim /home/ander/Proyectos/Vim/ejercicios/k07-ventanas/trabajo.java
```

Apenas salgas de nvim, copiá el prompt de abajo en Claude **antes de
abrir nvim otra vez** (abrir nvim borra la grabación).

## Prompt de entrega

```
/entrega k07 — Buffers y ventanas — ejercicios/k07-ventanas/
```
