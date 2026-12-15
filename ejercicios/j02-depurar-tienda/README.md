# KATA JAVA j02 — Depurar la tienda (cap. 17)

Terreno: el proyecto `java-lab/` (la tienda: `Main`, `Tienda`, `Cliente`,
`Producto`, `ProductoDigital`).

Una sola regla: sin flechas ni mouse. **No edites el código Java** y no
agregues ningún `println`: todo lo averiguás con el depurador. Las
respuestas van en `respuestas.md`, en esta misma carpeta.

Hacé todo en **una sola apertura de nvim** (al final escribís las
respuestas con `:e` desde el mismo nvim). Abrirlo de nuevo borra la
grabación de tus teclas.

## Parte 1 — El producto que no entró

Si corrés `Main`, la salida dice que Ana lleva **2** productos, pero `Main`
le agrega **3**.

1. Con el depurador, encontrá **cuál** de los tres no entró al carrito.
2. Encontrá **por qué**: qué método decidió que no entrara y qué valor
   devolvió.

## Parte 2 — ¿Adónde fue a parar?

1. Frená dentro de `Cliente.total()`, en la vuelta del `for` que procesa el
   producto `"Curso de Vim"`.
2. Desde ahí, entrá a la llamada `producto.precioFinal()`.
3. Anotá **en qué archivo caíste** y por qué ese y no otro.
4. Anotá cómo se ve la **pila de llamadas** en ese momento (todas sus filas,
   de arriba a abajo).

## Parte 3 — Frenar solo donde importa

1. Poné un breakpoint en el `for` de `Cliente.total()` que frene **solo**
   cuando el producto sea el `"Curso de Vim"` (sin frenar en los otros).
2. Agregá un watch que muestre cuánto vale `suma` en cada pausa.
3. Anotá cuánto vale `suma` justo **antes** de sumar el Curso de Vim.

## Parte 4 — Cambiar la historia sin tocar el código

1. Sin editar ningún archivo, hacé que esta vez Ana se lleve **los 3**
   productos (pista: el depurador puede cambiar el valor de una variable
   en vivo).
2. Dejá terminar el programa y copiá **toda** la salida de la consola.
3. Pegala en `respuestas.md`.

Si te trabás: revisá en GUIA.md la Sesión #55 y las notas de
`10 Debug y tests` en tu vault (Obsidian).

## Cómo se prueba y se entrega

No hay archivo objetivo: Claude lee tus respuestas en `respuestas.md` y tus
teclas en `teclas.log`, y corrige el **camino** (qué herramienta del
depurador usaste en cada parte y si había una más directa).

Abrilo con:

```
nvim /home/ander/Proyectos/Vim/java-lab/Main.java
```

Al terminar, `:e /home/ander/Proyectos/Vim/ejercicios/j02-depurar-tienda/respuestas.md`,
escribí las respuestas, guardá, salí y copiá el prompt de abajo en Claude
**antes de abrir nvim otra vez**.

## Prompt de entrega

```
/entrega j02 — Depurar la tienda — ejercicios/j02-depurar-tienda/
```
