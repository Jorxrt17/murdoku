import java.util.Arrays;
import java.util.Scanner;

public class Murdoku {

    static final int TAM = 7;

    // Identificadores de las zonas
    static final int PICNIC = 1;
    static final int JARDIN = 2;
    static final int ESTANQUE = 3;
    static final int CENADOR = 4;

    // Identificadores de los elementos
    static final int VACIO = 0;
    static final int SILLA = 1;
    static final int ALFOMBRA = 2;
    static final int ARBOL = 3;
    static final int FLORES = 4;
    static final int PIEDRA = 5;
    static final int MESA = 6;
    static final int OCUPADO = 7;
    static Scanner teclado = new Scanner(System.in);
    static Scanner sc = new Scanner(System.in);

    // Tablero donde se colocan los personajes
    static char[][] tablero = new char[TAM][TAM];

    // Elementos fijos del escenario
    static int[][] elementos = {
            { 0, 1, 1, 0, 4, 0, 4 },
            { 3, 2, 2, 0, 0, 0, 4 },
            { 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 5, 0, 0, 3 },
            { 1, 0, 0, 0, 0, 0, 1 },
            { 0, 0, 0, 0, 0, 0, 1 },
            { 2, 2, 1, 0, 1, 6, 0 }
    };

    // Zona a la que pertenece cada casilla
    static int[][] zonas = {
            { 1, 1, 1, 1, 2, 2, 2 },
            { 1, 1, 1, 1, 2, 2, 2 },
            { 1, 1, 3, 3, 2, 2, 2 },
            { 1, 1, 3, 3, 3, 2, 2 },
            { 1, 1, 3, 3, 4, 4, 4 },
            { 1, 1, 1, 3, 4, 4, 4 },
            { 1, 1, 1, 1, 4, 4, 4 }
    };

    // Datos de los personajes
    static String[] nombres = {
            "Avery", "Bruno", "Christian",
            "Daphne", "Ethan", "Fabian", "Vicky"
    };

    static char[] letras = {
            'A', 'B', 'C', 'D', 'E', 'F', 'V'
    };

    // Indica qué personajes ya están colocados
    static boolean[] colocados = new boolean[7];

    public static void main(String[] args) {
        do {
            colocar(tablero, letras, colocados, false, zonas);
        } while (colocados[6] == false);

    }

    // Devuelve el símbolo correspondiente a un elemento
    public static char simboloElemento(int elemento) {

        switch (elemento) {

            case SILLA:
                return 'S';

            case ALFOMBRA:
                return '=';

            case ARBOL:
                return 'T';

            case FLORES:
                return '*';

            case PIEDRA:
                return 'P';

            case MESA:
                return 'M';
            case OCUPADO:
                return 'x';

            default:
                return '.';

        }

    }

    // Comprueba si una casilla puede ser ocupada
    public static boolean esTransitable(int fila, int columna, char simboloElemento) {

        int elemento = elementos[fila][columna];

        return elemento == VACIO
                || elemento == SILLA
                || elemento == ALFOMBRA;

    }

    public static void mostrartablero(int[][] elementos, char[][] tablero) {
        for (int i = 0; i < colocados.length; i++) {
            for (int j = 0; j < colocados.length; j++) {
                if (tablero[i][j] != 'x') {
                    if (elementos[i][j] == 1 && tablero[i][j] != 'b' && tablero[i][j] != 'c') {
                        tablero[i][j] = simboloElemento(1);
                    }
                    if (elementos[i][j] == 2 && tablero[i][j] != 'a' && tablero[i][j] != 'c') {
                        tablero[i][j] = simboloElemento(2);
                    }
                    if (elementos[i][j] == 3) {
                        tablero[i][j] = simboloElemento(3);
                    }
                    if (elementos[i][j] == 4) {
                        tablero[i][j] = simboloElemento(4);
                    }
                    if (elementos[i][j] == 5) {
                        tablero[i][j] = simboloElemento(5);
                    }
                    if (elementos[i][j] == 6) {
                        tablero[i][j] = simboloElemento(6);
                    }
                    if (elementos[i][j] == 0 && tablero[i][j] != 'c' && tablero[i][j] != 'd') {
                        tablero[i][j] = simboloElemento(9);
                    }
                }

            }

        }
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                System.out.print((tablero[i][j]) + " ");
            }
            System.out.println();
        }

    }

    public static boolean flores(int x, int y, int[][] elementos) {
        int zonaflor[][] = new int[40][40];
        for (int i = 0; i < zonaflor.length; i++) {
            for (int j = 0; j < zonaflor.length; j++) {
                zonaflor[i][j] = 0;
            }
        }
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                if (elementos[i][j] == 4) {
                    if (i != 0) {
                        if (j != 0) {
                            zonaflor[i - 1][j - 1] = 1;
                        }
                        zonaflor[i - 1][j] = 1;
                        if (j != 0) {
                            zonaflor[i - 1][j + 1] = 1;
                        }

                    }
                    if (j != 6) {
                        zonaflor[i][j + 1] = 1;
                    }
                    if (j != 0) {
                        zonaflor[i][j - 1] = 1;
                        if (i != 6) {
                            zonaflor[i + 1][j - 1] = 1;

                        }
                    }
                    if (i != 6) {
                        zonaflor[i + 1][j] = 1;
                        if (j != 6) {
                            zonaflor[i + 1][j + 1] = 1;
                        }

                    }

                }

            }
        }

        if (zonaflor[x][y] == 1) {
            return true;

        } else {
            return false;
        }

    }

    public static boolean arboles(int x, int y, int[][] elementos) {

        int zonarbol[][] = new int[40][40];
        for (int i = 0; i < zonarbol.length; i++) {
            for (int j = 0; j < zonarbol.length; j++) {
                zonarbol[i][j] = 0;
            }
        }
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                if (elementos[i][j] == 3) {
                    if (i != 0) {
                        if (j != 0) {
                            zonarbol[i - 1][j - 1] = 1;
                        }
                        zonarbol[i - 1][j] = 1;
                        if (j != 6) {
                            zonarbol[i - 1][j + 1] = 1;
                        }

                    }
                    if (j != 6) {
                        zonarbol[i][j + 1] = 1;
                    }
                    if (j != 0) {
                        zonarbol[i][j - 1] = 1;
                        if (i != 6) {
                            zonarbol[i + 1][j - 1] = 1;

                        }
                    }
                    if (i != 6) {
                        zonarbol[i + 1][j] = 1;
                        if (j != 6) {
                            zonarbol[i + 1][j + 1] = 1;
                        }

                    }
                }
            }
        }

        if (zonarbol[x][y] == 1) {
            return true;

        } else {
            return false;
        }

    }

    public static void colocar(char[][] tablero, char[] letras, boolean[] colocados, boolean esTransitable,
            int[][] zonas) {
        int nombre = 0;

        int x = 0;
        int y = 0;
        int opcion = 0;
        System.out.println("1 Para colocar un personaje ");
        System.out.println("2 Para descolocar un personaje ");
        System.out.println("3 Finalizar");
        opcion = sc.nextInt();
        switch (opcion) {
            case 1:
                do {
                    mostrartablero(elementos, tablero);
                    personajerestantes(nombres, colocados, nombre);
                    nombre = sc.nextInt();
                    System.out.println("elige posicion x");
                    x = sc.nextInt();
                    System.out.println("elige posicion y");
                    y = sc.nextInt();
                    if (x < tablero.length && x >= 0 && y < tablero.length && y >= 0) {
                        if (colocados[nombre] == false && esTransitable == false) {
                            if (tablero[x][y] != 'x') {
                                if (nombre == 0) {
                                    if (tablero[x][y] == '=') {
                                        tablero[x][y] = 'a';
                                        colocados[nombre] = true;
                                    } else {
                                        System.out.println(
                                                "Avery solo se puede colocar en una alfombrilla , en estas casillas (=)");
                                    }

                                }
                                if (nombre == 1) {
                                    if (tablero[x][y] == 'S') {
                                        if (zonas[x][y] == 4) {
                                            tablero[x][y] = 'b';
                                            colocados[nombre] = true;
                                        } else {
                                            System.out.println(
                                                    "Bruno solo se puede colocar en la zona cebador casilla de zona (2)");
                                        }
                                    } else {
                                        System.out.println(
                                                "Bruno solo se puede colocar en una silla , en estas casillas (S)");
                                    }

                                }

                                if (nombre == 2) {

                                    if (zonas[x][y] == 1) {
                                        tablero[x][y] = 'c';
                                        colocados[nombre] = true;
                                    } else {
                                        System.out.println("Christian solo se puede poner en zona picnic (1) ");

                                    }

                                }
                                if (nombre == 3) {
                                    if (flores(x, y, elementos) == true) {
                                        if (arboles(x, y, elementos) == true) {
                                            tablero[x][y] = 'd';
                                            colocados[nombre] = true;
                                        } else {
                                            System.out.println("No esta colocado cerca de un arbol");
                                        }
                                    } else {
                                        System.out.println("No esta colocado cerca de una flor ");
                                    }
                                }

                                if (nombre == 4) {

                                    if (elementos[x][y] == 1) {
                                        tablero[x][y] = 'e';
                                        colocados[nombre] = true;
                                    } else {
                                        System.out.println("Ethan solo se puede poner en una silla ");

                                    }

                                }

                                if (nombre == 5) {
                                    if (colocados[4] == true) {
                                        if (zonas[x][y] == 3) {
                                            if (norte(tablero, x, y)) {
                                                tablero[x][y] = 'f';
                                                colocados[nombre] = true;

                                            }

                                        } else {
                                            System.out.println(
                                                    "Fabian solo se puede poner en el estanque y al norte de Ethan ");
                                        }
                                    } else {
                                        System.out
                                                .println("Primero has de colocar a Ethan para poder colocar a Fabian");
                                    }

                                }
                                if (nombre == 6) {
                                    if (victimafinal(colocados) == true) {
                                        tablero[x][y] = 'v';
                                        colocados[nombre] = true;
                                    } else {
                                        System.out.println("Faltan personas por colocar");
                                    }
                                }

                            } else {
                                System.out.println("Estas colocando un personaje en una x");
                            }
                        } else {
                            System.out.println("El personaje ya esta colocado o sitio no transitable  ");
                        }

                    } else {
                        System.out.println("No se puede colocar aqui el personaje por que te has salido del tablero ");
                    }
                } while (colocados[nombre] != true);
                colocarX(tablero, x, y);
                mostrartablero(elementos, tablero);
                break;
            case 2:
                mostrartablero(elementos, tablero);
                personajenorestantes(nombres, colocados, nombre);
                int eliminar = sc.nextInt();

                if (eliminar >= 0 && eliminar < colocados.length && colocados[eliminar] == true) {
                    colocados[eliminar] = false;
                    char letraEliminar = Character.toLowerCase(letras[eliminar]);

                    for (int i = 0; i < tablero.length; i++) {
                        for (int j = 0; j < tablero.length; j++) {
                            if (tablero[i][j] == letraEliminar) {
                                tablero[i][j] = ' ';
                            }
                        }
                    }
                    for (int i = 0; i < tablero.length; i++) {
                        for (int j = 0; j < tablero.length; j++) {
                            if (tablero[i][j] == 'x') {
                                tablero[i][j] = ' ';
                            }
                        }
                    }

                    for (int i = 0; i < tablero.length; i++) {
                        for (int j = 0; j < tablero.length; j++) {
                            if (tablero[i][j] == 'a' || tablero[i][j] == 'b' || tablero[i][j] == 'c' ||
                                    tablero[i][j] == 'd' || tablero[i][j] == 'e' || tablero[i][j] == 'f' ||
                                    tablero[i][j] == 'v') {
                                colocarX(tablero, i, j);
                            }
                        }
                    }

                    mostrartablero(elementos, tablero);
                } else {
                    System.out.println("El personaje no esta colocado ");
                }
                break;
            case 3:
                
                boolean terminado = false ;
                int zonaVicky = -1;
                for (int i = 0; i < tablero.length; i++) {
                    for (int j = 0; j < tablero.length; j++) {
                        if (tablero[i][j] == 'v') {
                            zonaVicky = zonas[i][j];
                        }
                    }
                }
                int personasEnZona = 0;
                char letraAsesino = ' ';

                for (int i = 0; i < tablero.length; i++) {
                    for (int j = 0; j < tablero.length; j++) {
                        char casilla = tablero[i][j];
                        if (zonas[i][j] == zonaVicky &&
                                (casilla == 'a' || casilla == 'b' || casilla == 'c' ||
                                        casilla == 'd' || casilla == 'e' || casilla == 'f' || casilla == 'v')) {
                            personasEnZona++;
                            if (casilla != 'v') {
                                letraAsesino = casilla;
                            }
                        }
                    }
                }

                
                if (personasEnZona == 2) {
                    String nombreAsesino = "";
                    for (int i = 0; i < letras.length; i++) {
                        if (Character.toLowerCase(letras[i]) == letraAsesino) {
                            nombreAsesino = nombres[i];
                        }
                    }
                    mostrartablero(elementos, tablero);
                    System.out.println(" Has resuelto el caso.");
                    System.out.println(
                            "Vicky estaba a solas con " + nombreAsesino + ". ¡El asesino es " + nombreAsesino + "!");
                            terminado= true ;

                } else {
                    System.out
                            .println("Solucion incorrecta: Vicky debe estar sola con el asesino en su zona (ahora hay "
                                    + (personasEnZona - 1) + " personas con ella).");
                                    terminado=false;

                }
                break;
                case 3 :
                    System.out.println("Finalizando...");
                    break;

        }

    }

    public static void colocarX(char[][] Tablero, int x, int y) {

        for (int i = 0; i < Tablero.length; i++) {
            if (tablero[x][i] != tablero[x][y]) {
                tablero[x][i] = simboloElemento(7);
            }

        }
        for (int i = 0; i < Tablero.length; i++) {
            if (tablero[i][y] != tablero[x][y]) {
                tablero[i][y] = simboloElemento(7);
            }

        }

    }

    public static boolean norte(char tablero[][], int x, int y) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                if (tablero[i][j] == 'e') {
                    if (x < i) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean victimafinal(boolean[] colocados) {
        int cont = 0;
        for (int i = 0; i < Murdoku.colocados.length; i++) {
            if (colocados[i] == true) {
                cont++;
            }
            if (cont == 5) {
                return true;
            }
        }
        return false;
    }

    public static void personajerestantes(String[] nombres, boolean[] colocados, int no) {
        for (int i = 0; i < colocados.length; i++) {
            if (colocados[i] == false) {
                System.out.println(i + " numero del personaje :" + nombres[i]);
            }
        }

    }

    public static void personajenorestantes(String[] nombres, boolean[] colocados, int no) {
        for (int i = 0; i < colocados.length; i++) {
            if (colocados[i] == true) {
                System.out.println(i + " numero del personaje :" + nombres[i]);
            }
        }

    }

}
