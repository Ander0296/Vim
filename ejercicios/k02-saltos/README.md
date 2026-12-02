# KATA k02 — Moverse y saltar (cap. 3)

## Enunciado

Abrí **solo** `trabajo.java` con nvim (`nvim trabajo.java`) y arreglá lo
que dice el reporte del compilador que está arriba de todo, en las
líneas 1-5 (compiler report). Cuando termines, el archivo tiene que quedar
**igual** a `objetivo.java`. Podés mirarlo antes de empezar, con
`bat objetivo.java`, pero no lo abras en nvim.

Única regla: **sin flechas y sin mouse**. Todo lo demás, como te salga.

Son 4 errores:
- falta un `;` (`';' expected`);
- un nombre mal escrito (`cannot find symbol: variable`);
- falta un import (`cannot find symbol: class List`): el import va arriba,
  debajo del de `ArrayList`;
- un tipo equivocado (`incompatible types`: un texto donde va un número).

Las líneas 1-5 (el reporte) quedan como están. Cuando termines, guardá y
salí con `:x`.

Si te trabás: revisá las Sesiones #11 a #16 de GUIA.md.

## Cómo se prueba y se entrega

Tus teclas se graban solas. Apenas salgas con `:x`, copiá el prompt de
abajo en Claude **antes de abrir nvim otra vez** (abrir nvim borra la
grabación). Claude lee tus teclas, compara `trabajo.java` con
`objetivo.java` y te dice qué estuvo bien y dónde había un camino
mejor.

## Prompt de entrega

```
/entrega k02 — Moverse y saltar — ejercicios/k02-saltos/
```
