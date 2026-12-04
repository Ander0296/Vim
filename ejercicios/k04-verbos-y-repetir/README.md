# KATA k04 — Verbos, punto y macros (cap. 6)

## Qué se entrena

- Hacer un cambio UNA vez y repetirlo con `.` (dot repeat, la repetición con punto).
- Grabar una secuencia con `qq … q` y reproducirla con `@q` (macro, grabación).
- Los verbos del capítulo: `c`, `d`, `gU`, con movimientos y objetos (`iw`, `t`, `$`…).

Única regla: **sin flechas y sin mouse**. Todo lo demás, como te salga.
Si algo sale mal: `u` deshace, `Ctrl-r` rehace.

## Cómo abrirlo

`nvim /home/ander/Proyectos/Vim/ejercicios/k04-verbos-y-repetir/trabajo.java`

No abras `objetivo.java` en nvim: es contra lo que se compara. Mirarlo
antes con `bat` está permitido.

## Pasos

**Parte 1 — constantes en MAYÚSCULAS**
1. Las dos constantes `max_stock` y `min_stock` tienen que quedar
   `MAX_STOCK` y `MIN_STOCK`. Hacé la primera; la segunda tiene que
   salir con una sola tecla de cambio.

**Parte 2 — renombrar `cant` a `cantidad`**
2. La variable `cant` aparece 7 veces (campo, parámetro, `this.cant`,
   dentro de `sumar` y en el `return`). Todas pasan a llamarse `cantidad`.
   `getCantidad` NO se toca: ya está bien.
3. Cambiá la primera a mano; las otras 6, con búsqueda + punto.

**Parte 3 — la lista de frutas**
4. Cada línea `String fN = "fruta";` de `cargar()` tiene que quedar
   `productos.add("fruta");`.
5. Hacé la primera línea GRABANDO una macro (que termine parada en la
   línea siguiente) y las otras 5 reproduciéndola.

6. Guardá y salí con `:wq`.

Si te trabás: revisá las Sesiones #26, #27 y #28 de GUIA.md.

## Cómo se prueba y se entrega

`nvim -d /home/ander/Proyectos/Vim/ejercicios/k04-verbos-y-repetir/trabajo.java /home/ander/Proyectos/Vim/ejercicios/k04-verbos-y-repetir/objetivo.java`
tiene que mostrar CERO diferencias.

Tus teclas se graban solas en `teclas.log`. Apenas salgas, copiá el
prompt de abajo en Claude **antes de abrir nvim otra vez** (abrir nvim
borra la grabación).

## Prompt de entrega

```
/entrega k04 — Verbos, punto y macros — ejercicios/k04-verbos-y-repetir/
```
