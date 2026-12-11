# Proyecto murdoku
Juego de consola inspirado en los puzles tipo Murdoku: se colocan siete personajes en un tablero de 7x7 respetando las pistas de cada uno. Cada vez que se coloca un personaje, su fila y su columna quedan bloqueadas con una x.
Cómo se juega
Menú principal

Se repite hasta que Vicky está colocada:

Opción	Acción
1	Colocar un personaje
2	Descolocar un personaje
3	Finalizar
Colocar un personaje (opción 1)

Se muestra el tablero y los personajes sin colocar. Después se piden tres números, uno por línea:

Número del personaje
Posición x (fila, de 0 a 6)
Posición y (columna, de 0 a 6)

Si la colocación no es válida, se muestra un mensaje y se vuelve a pedir hasta que se consiga colocar al personaje.

Descolocar un personaje (opción 2)

Se muestran los personajes ya colocados y se pide el número del que se quiere quitar.

Personajes
Nº	Nombre	Letra	Regla de colocación
0	Avery	a	Solo sobre una alfombra (=)
1	Bruno	b	Solo sobre una silla (S) situada en la zona Cenador
2	Christian	c	Solo en la zona Picnic
3	Daphne	d	Debe estar junto a una flor y junto a un árbol (casillas contiguas, incluidas diagonales)
4	Ethan	e	Solo sobre una silla
5	Fabian	f	Solo en la zona Estanque y en una fila más al norte que Ethan (Ethan debe estar colocado antes)
6	Vicky	v	Víctima: solo se puede colocar cuando ya hay 5 personajes colocados
Símbolos del tablero
Símbolo	Significado
.	Casilla vacía
S	Silla
=	Alfombra
T	Árbol
*	Flores
P	Piedra
M	Mesa
x	Casilla bloqueada (misma fila/columna que un personaje ya colocado)
a–f, v	Personajes colocados
Zonas
Id	Zona
1	Picnic
2	Jardín
3	Estanque
4	Cenador
Estructura del código

Todo está en un único archivo.

Datos
TAM: tamaño del tablero (7).
Constantes de zonas (PICNIC, JARDIN, ESTANQUE, CENADOR) y de elementos (SILLA, ALFOMBRA, ARBOL, FLORES, PIEDRA, MESA, OCUPADO).
elementos[][]: objetos fijos del escenario.
zonas[][]: zona de cada casilla.
nombres[] y letras[]: datos de los personajes.
tablero[][]: tablero de caracteres donde se colocan los personajes.
colocados[]: qué personajes ya están puestos.
Métodos
Método	Descripción
main	Repite colocar(...) hasta que Vicky está colocada.
simboloElemento(int)	Devuelve el carácter que representa a un elemento.
esTransitable(int, int, char)	Indica si una casilla es vacía, silla o alfombra. (No se usa actualmente.)
mostrartablero(...)	Rellena el tablero con los símbolos de los elementos y lo imprime.
flores(x, y, elementos)	Devuelve true si la casilla está junto a una flor.
arboles(x, y, elementos)	Devuelve true si la casilla está junto a un árbol.
colocar(...)	Muestra el menú, valida las reglas y coloca o descoloca personajes.
colocarX(...)	Bloquea con x la fila y la columna del personaje recién colocado.
norte(...)	Comprueba que la fila indicada está por encima de la de Ethan.
victimafinal(...)	Devuelve true cuando hay 5 personajes colocados (condición para Vicky).
personajerestantes(...)	Lista los personajes sin colocar.
personajenorestantes(...)	Lista los personajes ya colocados.