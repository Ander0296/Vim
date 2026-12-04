# KATA k03 — Abrir y manejar archivos (cap. 4)

## Qué se entrena

- Abrir archivos con el **picker** (selector), tipeando un pedazo del nombre.
- Crear, renombrar y borrar archivos con el **explorador** (explorer).

Única regla: **sin flechas y sin mouse**. Todo lo demás, como te salga.

## Antes de empezar (importante)

Esta carpeta está DENTRO del repo Vim, así que la **raíz (root)** que
detecta LazyVim es el repo entero. Por eso, en esta kata usá las
versiones de **cwd**, que se quedan en la carpeta `proyecto/`:

- picker de archivos: `Space fF` (no `Space Space`)
- explorador: `Space E` (no `Space e`)

No abras nada de la carpeta `objetivo/`: es la que usa Claude para
comparar.

## Pasos

1. Abrí nvim **una sola vez**, sin archivo, parado en `proyecto/`:
   `cd /home/ander/Proyectos/Vim/ejercicios/k03-archivos/proyecto && nvim`
2. **Picker** → abrí `Carrito.java`. En la línea `total = total + precio`
   falta el `;` del final: agregalo.
3. **Picker** → abrí `Cliente.java`. En la línea
   `private final String nombree;` sobra una `e`: dejalo `nombre`.
4. **Picker** → abrí `Producto.java`. Debajo de la línea
   `private double precio;` agregá una línea nueva:
   `private int stock;` (con la misma sangría que la de arriba).
5. Guardá todo con `:wa` (write all: guardar todos los archivos abiertos).
6. **Explorador** → en la carpeta `src/main/java/tienda/servicio/`,
   creá un archivo nuevo y vacío llamado `Descuento.java`.
7. **Explorador** → en esa misma carpeta, borrá el archivo `Viejo.java`.
8. **Explorador** → en `src/test/java/tienda/servicio/`, renombrá
   `CarritoTests.java` a `CarritoTest.java` (sin la `s`). En Java, el
   archivo tiene que llamarse igual que la clase de adentro, que es
   `CarritoTest`.
9. Salí de nvim con `:qa` (quit all: cerrar todo). Si te pregunta por
   cambios sin guardar, usá `:wqa`.

Si te trabás: revisá las Sesiones #17, #18 y #19 de GUIA.md.

## Cómo se prueba y se entrega

Tus teclas se graban solas. Apenas salgas, copiá el prompt de abajo en
Claude **antes de abrir nvim otra vez** (abrir nvim borra la
grabación). Claude compara `proyecto/` con `objetivo/`, lee tus teclas
y te dice qué estuvo bien y dónde había un camino mejor.

## Prompt de entrega

```
/entrega k03 — Abrir y manejar archivos — ejercicios/k03-archivos/
```
