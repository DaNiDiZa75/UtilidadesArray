import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Ejer6_1Arrays {
    /*6.1 · Clasificación de una liga de fútbol
        Una liga tiene N equipos (pide N y valida que esté entre 4 y 10). Guarda sus nombres en String[] equipos y, para cada
        equipo, sus partidos ganados, empatados y perdidos en int[][] resultados = new int[N][3]; (columna 0 = G, 1 = E, 2 = P).
        • 1. Pide el nombre y los partidos G, E y P de cada equipo.
        • 2. Calcula los puntos de cada equipo (victoria = 3 pts, empate = 1 pt, derrota = 0 pts) y guárdalos en int[] puntos.
        • 3. Ordena la clasificación de mayor a menor puntuación con el método de la burbuja. Al intercambiar dos equipos,
        debes sincronizar puntos, equipos y la fila completa de resultados.
        • 4. Muestra la tabla clasificatoria alineada: Posición (1..N), Equipo, G, E, P y Puntos.
        • 5. Muestra los nombres de los dos últimos equipos (descenso) y cuántos equipos superan la media de puntos.
        Aclaraciones y casos límite: En caso de empate a puntos entre dos equipos, mantén el orden relativo de entrada (usa < estricto
        en la burbuja). Recuerda que resultados[j] es un int[], por lo que puedes intercambiar dos filas enteras usando int[] auxFila =
        resultados[j];.
        Conceptos clave: Ordenación sincronizada de array 1D + array paralelo + filas de matriz 2D.
        */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int N = 0;
        do{
            System.out.println("Ponga el numero de equipos de la liga: ");
            N = sc.nextInt();
            if (N < 4 || N > 10) {
                System.out.println("Debe de estar entre 4 y 10");
            }
        }while(N < 4 || N > 10);
        sc.nextLine();
        String[] equipos = new String[N];
        for(int i = 0; i< equipos.length;i++){
            System.out.println("Nombre del equipo: "+(i+1));
            String nombreEquipo = sc.next();
            equipos[i] = nombreEquipo;
        }
        System.out.println(Arrays.toString(equipos));

        //punto 1 y 2
        int punto = 0;
        Integer[][] resultados = new Integer[N][3];
        int[] puntos = new int[N];
        for(int i = 0; i<equipos.length;i++){
            punto = 0;
            resultados[i][0] = random.nextInt(0,11);
            resultados[i][1] = random.nextInt(0,5);
            resultados[i][2] = random.nextInt(0,11);
            System.out.println(resultados[i][0]+"-"+resultados[i][1]+"-"+resultados[i][2]);
            punto += (resultados[i][0] * 3) +(resultados[i][1] * 1)+(resultados[i][2] * 0);
            System.out.println("El equipo "+equipos[i]+" tiene "+punto+ " puntos");
            puntos[i] = punto;
        }
        
        
        //punto 3
        for (int pasadas = 0; pasadas < puntos.length - 1; pasadas++) {
            // CORREGIDO: Se añade "- 1" para evitar el error ArrayIndexOutOfBoundsException
            for (int i = 0; i < puntos.length - pasadas - 1; i++) {
                if (puntos[i] < puntos[i + 1]) { // Orden de mayor a menor
                    
                    // Intercambio en el array de puntos
                    int auxPuntos = puntos[i];
                    puntos[i] = puntos[i + 1];
                    puntos[i + 1] = auxPuntos;

                    // Intercambio en el array de equipos
                    String auxEquipo = equipos[i];
                    equipos[i] = equipos[i + 1];
                    equipos[i + 1] = auxEquipo;

                    // Intercambio de la fila completa en la matriz de resultados
                    Integer[] auxFila = resultados[i];
                    resultados[i] = resultados[i + 1];
                    resultados[i + 1] = auxFila;
                }
            }
        }
        for (int i = 0; i < equipos.length; i++) {
                        System.out.println(equipos[i] + " -> G: " + resultados[i][0] + 
                       " | E: " + resultados[i][1] + 
                       " | P: " + resultados[i][2] + 
                       " | Puntos: " + puntos[i]);
        }

        //punto 5
        //media
        int suma = 0;
        for(int i = 0;i<puntos.length;i++){
            suma += puntos[i];
        }
        int media = suma / puntos.length;

        //descensos
        System.out.println("Equipos que superan la media: ");
        for(int i = 0; i< puntos.length;i++){
            if(puntos[i] >= media){
                System.out.println(equipos[i]);
            }
        }
        System.out.println("Equipos que descienden: "+ equipos[equipos.length-1]    +", "+equipos[equipos.length-2]);
        
    }
}

