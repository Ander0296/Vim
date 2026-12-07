# KATA k05 — Objetos de texto (cap. 7)

## Qué se entrena

- Actuar sobre un objeto de texto (text object) sin importar dónde esté el cursor adentro: `<verbo><i/a><objeto>`.
- Objetos de código: comillas, argumento, bloque (`if`), función.
- Elegir un objeto "a la vista" con `S` (flash treesitter) cuando no sabés cómo se llama.
- Llegar a cada lugar con saltos (`s`, `]f`, `NG`, `%`...) y no con `j` repetido.

Única regla: **sin flechas y sin mouse**. Todo lo demás, como te salga.
Si algo sale mal: `u` deshace, `Ctrl-r` rehace.

## Cómo abrirlo

`nvim /home/ander/Proyectos/Vim/ejercicios/k05-objetos-de-texto/trabajo.java`

No abras `objetivo.java` en nvim (abrir nvim borra la grabación de tus
teclas). Mirarlo antes con `bat` está permitido.

## Pasos

1. El cliente por defecto `"Juan Perez"` pasa a ser `"Sin nombre"`.
   Las comillas se quedan.
2. El constructor pierde el parámetro `boolean urgente`, con su coma:
   tiene que quedar `(String cliente, double total)`.
3. En `calcularDescuento`, el `if` entero desaparece (condición, llaves
   y todo lo de adentro). Solo queda el `return total * ...`.
4. El método `imprimirTodo` desaparece completo, firma incluida.
5. En `resumen`, todo lo que va entre `return` y el `;` pasa a ser
   solo `cliente`.
6. Guardá y salí con `:wq`.

Las líneas en blanco que queden de más no importan.

Si te trabás: revisá las Sesiones #30 y #31 de GUIA.md.

## Cómo se prueba y se entrega

No hace falta que lo compares vos: Claude compara `trabajo.java` contra
`objetivo.java` y lee tus teclas de `teclas.log`.

Apenas salgas de nvim, copiá el prompt de abajo en Claude **antes de
abrir nvim otra vez** (abrir nvim borra la grabación).

## Prompt de entrega

```
/entrega k05 — Objetos de texto — ejercicios/k05-objetos-de-texto/
```
