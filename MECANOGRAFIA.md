# MECANOGRAFÍA — frases de práctica (ttyper)

Una entrada por sesión de la guía. La frase va natural acá; aplanada
(una palabra por línea) en ~/.config/ttyper/texts/Vim-sNN.txt.
Append-only: las frases no se editan después.

s01 — Por qué Vim:
Vim significa "Vi improved"; los comandos con `:` como `:w` y `:q` vienen de ex.

s02 — Neovim y LazyVim:
Neovim es un fork de Vim con Lua; LazyVim es Neovim más plugins ya configurados.

s03 — Terminal y fuente:
LazyVim pide una terminal con GPU, como Kitty, y una Nerd Font para los íconos.

s04 — Instalar Neovim:
En Arch se instala con pacman -S neovim; treesitter necesita gcc.

s05 — Salir y carpetas:
Para salir sin guardar: Esc, :q! y Enter; la config vive en ~/.config/nvim.

s06 — Lazy.nvim:
Espacio y l abre Lazy; S sincroniza los plugins y q cierra la ventana.

s07 — Dot files:
Mi config vive en ~/.config/nvim, versionada con git junto a lazy-lock.json.

s08 — Modos Normal e Insert:
Esc vuelve a Normal; i escribe antes, a después, I y A en la línea.
En Normal p es put; Ctrl-r rehace, pero en Insert Ctrl-r + pega.

s09 — o/O, gi y modo Visual:
o abre una línea debajo y O arriba; gi vuelve a escribir donde estabas.

s10 — Modo Command:
Con :x guardo y salgo; en el menú de : Tab recorre y Ctrl-y acepta.

s11 — Flash:
Con s y dos letras salto a lo que veo; al final de la línea uso A o $.

s12 — Scroll y modo z:
Ctrl-d baja media pantalla; zt, zb y zz mueven la pantalla, no el cursor.

s13 — hjkl y conteos:
Sin flechas: con 5j bajo cinco líneas y con 15k subo quince.

s14 — f, t y palabras:
Con dt) borro hasta el paréntesis; w, e y b me mueven por palabras.

s15 — WORDs y destinos de línea:
Con ^ voy al primer texto, con 0 a la columna cero y con $ al final.

s16 — saltos a líneas e historial:
Con 44G llego al error, con gg voy arriba y con Ctrl-o vuelvo.

s17 — selector de archivos:
Con Space Space abro el picker, tipeo ususer y con Enter abro el archivo.

s18 — raíz contra directorio de trabajo:
Si el picker queda encerrado en un módulo, salgo con Esc y abro Space fF.

s19 — explorador de Snacks:
Con Space e abro el árbol, con a creo Pedido.java y con r lo renombro.

s20 — mini.files:
En mini.files borro con dd, creo con o y guardo todo con = y después y.

s21 — Lazy Extras:
Con :LazyExtras busco el extra, aprieto x y reinicio nvim para activarlo.

s22 — desactivar un plugin:
Para apagar un plugin escribo return { { "akinsho/bufferline.nvim", enabled = false } }

s23 — atajos en keys:
En keys pongo { "<leader>e", function() end, desc = "mini.files" } y se fusiona.

s24 — callbacks:
Un callback es function() end; corre cada vez que aprieto <leader>fm.

s25 — opts como función y plugins de terceros:
Para tocar una lista uso opts = function(_, opts) table.insert(opts.keys, 7, x) end
Para instalar un plugin escribo return { "dueño/repo", opts = {} } y reinicio.

s26 — el verbo d:
Un comando es verbo + conteo + movimiento: d3w borra tres palabras.
Con dt; borro hasta antes del punto y coma; con df; lo incluyo.

s27 — c, dd, r y J:
Con ct; reescribo el resto; con cc reescribo la línea; con r; arreglo un dos puntos.

s28 — punto y macros:
Grabo con qq, termino con q y repito con @q; el punto repite el último cambio.

s29 — saltos con corchetes:
Con d} borro hasta la línea vacía; con ]} salto afuera del bloque {}.
Con ]e voy al próximo error, con ]h al cambio y con ]f al método.

s30 — objetos de texto:
Con ci" cambio el String, con ci( los argumentos y con daw la palabra.
Con daf borro el método entero y con cin{ cambio las llaves siguientes.

s31 — S, remoto y parejas:
Con cS elijo el objeto con etiquetas; con % salto de { a su }.
Con gsr"' cambio las comillas y con gsd( borro los paréntesis.

s32 — pegar, copiar y visual:
Con yiw copio la palabra; con ddp bajo la línea y con P pego arriba.
Con Ctrl-v marco el bloque; con I escribo final; en todas las líneas.

s33 — registros:
Con "_dd borro sin pisar; con "0p pego lo último que copié con y.
Con "ayiw guardo en a; con "Ay agrego al final y con "ap pego.

s34 — grabaciones y yanky:
Con qa grabo en a; con @a la repito y con @@ repito la última.
Con "ap pego la macro; la corrijo y con "ayiw la guardo otra vez.

s35 — buffers:
Con Space coma elijo un buffer abierto; con Space bd lo cierro sin borrar el archivo.

s36 — ventanas:
Con Space wv parto al lado; con Ctrl-l salto y con Space wd cierro.

s37 — sesiones y pliegues:
Con Space qq salgo; mañana con s en el dashboard vuelvo a mis ventanas.

s38 — LSP y Mason:
Si jdtls falla, miro Space cl y después corro :lsp restart.

s39 — diagnósticos y Quick Fix:
Con ]e salto al error, Space cd lo leo y ]q paso al siguiente archivo.

s40 — acciones de código y formateo:
Con Space ca importo la clase; Space cf formatea y :w también lo hace.

s41 — definición, referencias y símbolos:
Con gd salto a la definición, Ctrl-o vuelvo y gr lista las referencias.
Con K leo el Javadoc; con Space ss y meth veo solo métodos.

s42 — marcas:
Con mA marco el método, salto a otro archivo y vuelvo con 'A.

s43 — buscar:
Con /producto\C busco solo la variable; n baja, N sube y Esc apaga.

s44 — buscar en el proyecto:
Con Space / busco en todo el proyecto; Alt-t manda todo a Trouble.

s45 — reemplazar:
Con g/ busco ba(r|z|n) y reemplazo por foo$1; Enter aplica el cambio.

s46 — sustituir con :s:
Con :%s/viejo/nuevo/g reemplazo en todo el archivo; sin g, solo el primero.
Selecciono con V, aprieto : y Vim escribe '<,'> por mí.

s47 — grug-far y cases:
Con Space sr reemplazo en todo el proyecto; antes hago commit por las dudas.
En Java uso camelCase para variables, PascalCase para clases y FIZZ_BUZZ para constantes.

s48 — :g y :norm:
Con :g/println/d borro los prints; con :v/import/d, todo lo que no importa.
Selecciono con V y escribo :'<,'>norm! A; para cerrar cada línea.

s49 — comentar y sumar:
Comento la línea con gcc y el párrafo con gcap; otra vez y vuelve.
Con Ctrl-a el 99 pasa a 100; con xp arreglo pirvate y queda private.

s50 — sangría y filtros:
Con >> corro la línea a la derecha; con =ap arreglo la sangría del párrafo.
Selecciono con V, escribo !sort y las líneas quedan ordenadas; con u vuelven.

s51 — snippets:
Escribo fori, acepto con Ctrl-y y salto de campo en campo con Tab.
Con sysout y Ctrl-y sale System.out.println(); sin escribirlo a mano.

s52 — terminal y git:
Con Space gs veo qué cambié; con Tab preparo el archivo para el commit.
Si nvim desaparece fue Ctrl-z; escribo fg y vuelve como estaba.

s53 — stage por pedazos y diff:
Con Space ghs preparo solo este pedazo; con Space ghr lo descarto.
En el diff, dp manda lo mío al otro lado y do lo trae.

s54 — IA en LazyVim:
El autor corre Claude Code en otra terminal; dentro de nvim no usa IA.

s55 — depurar con DAP:
Con Space db pongo la barrera y con Space dc corro hasta ella.
dO pasa por encima, di entra al método y do sale de él.

s56 — depuración remota:
En remoto no lanzo el programa: me conecto por un puerto, como el 5005.

s57 — tests en Java:
En Java, Space tt corre la clase de tests y Space tr el test cercano.

s58 — config de plugins:
El setup({ a = 1 }) del README se porta a opts = { a = 1 }.

s59 — opciones del editor:
Con vim.opt.wrap = false en options.lua, el ajuste queda fijo al reiniciar.

s60 — la ayuda de nvim:
En la ayuda, Ctrl-] sigue el enlace y Ctrl-o me devuelve adonde estaba.
