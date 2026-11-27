package MetodosProyecto;

import java.util.Arrays;
import java.util.Scanner;

public class Busquedas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // E1
        System.out.println("=== E1: ¿Dónde está? ===");
        int[] datos = new int[10];
        rellenarAleatorio(datos, 1, 20);
        System.out.print("Array generado: ");
        mostrar(datos);
        System.out.println();

        System.out.print("Introduce un número a buscar (0 para salir): ");
        int num = sc.nextInt();
        while (num != 0) {
            int pos = busquedaLineal(datos, num);
            if (pos != -1) {
                System.out.println("El número " + num + " está en la posición " + pos);
            } else {
                System.out.println("El número " + num + " no está en el array");
            }
            System.out.print("Introduce otro número a buscar (0 para salir): ");
            num = sc.nextInt();
        }

        // E2
        System.out.println("\n=== E2: contarMayoresQue ===");
        int[] pruebaE2 = {7, 3, 9, 4, 6};
        System.out.println("Mayores que 5: " + contarMayoresQue(pruebaE2, 5));

        // E3
        System.out.println("\n=== E3: Primitiva ===");
        int[] ganadora = new int[6];
        int[] apuesta = new int[6];
        rellenarAleatorio(ganadora, 1, 49);

        System.out.println("Introduce tus 6 números (entre 1 y 49):");
        for (int i = 0; i < apuesta.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            apuesta[i] = sc.nextInt();
        }

        int aciertos = 0;
        for (int i = 0; i < apuesta.length; i++) {
            if (esta(ganadora, apuesta[i])) {
                aciertos++;
            }
        }
        System.out.print("Combinación ganadora: ");
        mostrar(ganadora);
        System.out.println("\nHas acertado " + aciertos + " números.");

        // E4
        System.out.println("\n=== E4: ultimaAparicion ===");
        int[] pruebaE4 = {3, 8, 3, 1};
        System.out.println("Última aparición de 3: " + ultimaAparicion(pruebaE4, 3));
        System.out.println("Última aparición de 5: " + ultimaAparicion(pruebaE4, 5));

        // E5
        System.out.println("\n=== E5: todasLasPosiciones ===");
        int[] pruebaE5a = {3, 8, 3, 1, 3};
        int[] pruebaE5b = {3, 8};
        System.out.println("Posiciones del 3: " + Arrays.toString(todasLasPosiciones(pruebaE5a, 3)));
        System.out.println("Posiciones del 5: " + Arrays.toString(todasLasPosiciones(pruebaE5b, 5)));

        // E6
        System.out.println("\n=== E6: Buscar en el grupo ===");
        sc.nextLine();
        String[] clase = {"Ana", "Carlos", "Lucía", "Marta", "Pablo", "Elena", "Javier", "Sofía"};
        System.out.print("Introduce un nombre de la clase: ");
        String nombreBuscado = sc.nextLine();
        int posNombre = buscarNombre(clase, nombreBuscado);
        if (posNombre != -1) {
            System.out.println(nombreBuscado + " está en la posición " + posNombre);
        } else {
            System.out.println(nombreBuscado + " no está en el grupo");
        }

        // E7
        System.out.println("\n=== E7: El primer suspenso ===");
        double[] notas = {7.5, 6.0, 4.25, 8.0, 3.5};
        int posSuspenso = primerSuspenso(notas);
        if (posSuspenso != -1) {
            System.out.println("El primer suspenso es el número de lista " + (posSuspenso + 1));
        } else {
            System.out.println("Han aprobado todos");
        }

        // E8
        System.out.println("\n=== E8: ¿Cuánto cuesta buscar? ===");
        int[] tamanos = {10, 1000, 100000};
        for (int i = 0; i < tamanos.length; i++) {
            int[] v = new int[tamanos[i]];
            rellenarAleatorio(v, 1, 1000000);
            int comps = comparacionesLineal(v, -1);
            System.out.println("Tamaño " + tamanos[i] + " -> " + comps + " comparaciones");
        }

        // E9
        System.out.println("\n=== E9: Sin repetidos ===");
        int[] sinRepetidos = new int[6];
        rellenarSinRepetir(sinRepetidos, 1, 49);
        System.out.print("Array sin repetidos: ");
        mostrar(sinRepetidos);
        System.out.println();

        sc.close();
    }

    // Métodos auxiliares
    public static void rellenarAleatorio(int[] v, int min, int max) {
        for (int i = 0; i < v.length; i++) {
            v[i] = (int) (Math.random() * (max - min + 1)) + min;
        }
    }

    public static void mostrar(int[] v) {
        for (int i = 0; i < v.length; i++) {
            if (i > 0) {
                System.out.print(" - ");
            }
            System.out.print(v[i]);
        }
    }

    // Ejercicio 1
    public static int busquedaLineal(int[] v, int x) {
        for (int i = 0; i < v.length; i++) {
            if (v[i] == x) {
                return i;
            }
        }
        return -1;
    }

    // Ejercicio 2
    public static int contarMayoresQue(int[] v, int x) {
        int contador = 0;
        for (int i = 0; i < v.length; i++) {
            if (v[i] > x) {
                contador++;
            }
        }
        return contador;
    }

    // Ejercicio 3
    public static boolean esta(int[] v, int x) {
        for (int i = 0; i < v.length; i++) {
            if (v[i] == x) {
                return true;
            }
        }
        return false;
    }

    // Ejercicio 4
    public static int ultimaAparicion(int[] v, int x) {
        for (int i = v.length - 1; i >= 0; i--) {
            if (v[i] == x) {
                return i;
            }
        }
        return -1;
    }

    // Ejercicio 5
    public static int contarApariciones(int[] v, int x) {
        int contador = 0;
        for (int i = 0; i < v.length; i++) {
            if (v[i] == x) {
                contador++;
            }
        }
        return contador;
    }

    public static int[] todasLasPosiciones(int[] v, int x) {
        int total = contarApariciones(v, x);
        int[] posiciones = new int[total];
        int indice = 0;

        for (int i = 0; i < v.length; i++) {
            if (v[i] == x) {
                posiciones[indice] = i;
                indice++;
            }
        }
        return posiciones;
    }

    // Ejercicio 6
    public static int buscarNombre(String[] grupo, String nombre) {
        for (int i = 0; i < grupo.length; i++) {
            if (grupo[i].equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
    }

    // Ejercicio 7
    public static int primerSuspenso(double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] < 5.0) {
                return i;
            }
        }
        return -1;
    }

    // Ejercicio 8
    public static int comparacionesLineal(int[] v, int x) {
        int comparaciones = 0;
        for (int i = 0; i < v.length; i++) {
            comparaciones++;
            if (v[i] == x) {
                return comparaciones;
            }
        }
        return comparaciones;
    }

    // Ejercicio 9
    public static boolean estaHasta(int[] v, int x, int limite) {
        for (int i = 0; i < limite; i++) {
            if (v[i] == x) {
                return true;
            }
        }
        return false;
    }

    public static void rellenarSinRepetir(int[] v, int min, int max) {
        for (int i = 0; i < v.length; i++) {
            int candidato;
            do {
                candidato = (int) (Math.random() * (max - min + 1)) + min;
            } while (estaHasta(v, candidato, i));
            v[i] = candidato;
        }
    }
}