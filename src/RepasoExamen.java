import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class RepasoExamen {
    public static void main(String[] args) {
        //4.1
        //ejercicio4_1();

        //4.2
        //ejercicio4_2();

        //4.3
        //ejercicio4_3();

        //4.4
        //ejercicio4_4();

        //4.5
        //ejercicio4_5();

        //4.6
        //ejercicio4_6();

        //B.2
        ejercicioB_2();
    }

    //Ejercicio 4.1 BURBUJA PASO A PASO
    public static void ejercicio4_1(){
        int[] v = {5, 1, 4, 2, 8, 7, 3, 6};
        
        //para ordenar
        System.out.println("Inicial: "+Arrays.toString(v));
        for(int i = 0; i < v.length; i++){
            for(int j = 0; j < v.length - 1; j++){
                if(v[j] > v[j+1]){
                    int aux = v[j];
                    v[j] = v[j+1];
                    v[j+1] = aux;
                }else{
                    continue;
                }
                
            }
            System.out.println("Pasada "+ (i+1) +": "+ Arrays.toString(v));
        }
    }

    //Ejercicio 4.2 BURBUJA MEJORADA
    public static void ejercicio4_2(){
        int[] v = {8, 7, 6, 5, 4, 3, 2, 1};
        Integer comparaciones = 0;
        Integer intercambios = 0;

        //para ordenar
        System.out.println("Inicial: "+Arrays.toString(v));

        for(int i = 0; i < v.length - 1; i++){
            boolean hayCambios = false;
            for(int j = 0; j < v.length - 1 - i; j++){
                comparaciones++;
                if(v[j] > v[j+1]){
                    int aux = v[j];
                    v[j] = v[j+1];
                    v[j+1] = aux;
                    intercambios++;
                    hayCambios = true;
                }else{
                    continue;
                }
            }
            if (!hayCambios) {
                break;
            }
           
            System.out.println("Pasada "+ (i+1) +": "+ Arrays.toString(v));
        }
        System.out.println("Comparaciones: "+ comparaciones + " Intercambios: "+ intercambios);
    }

    //Ejercicio 4.3 SELECCION DIRECTA
    public static void ejercicio4_3(){
        Random random = new Random();
        int[] v = new int[10];
        for(int i = 0; i < v.length; i++){
            v[i] = random.nextInt(1,101);
        }
        System.out.println("Lista de numeros aleatorios: "+ Arrays.toString(v));
        
        for(int i = 0; i < v.length; i++){
            Integer posMax = i;
            for(int j = i+1; j < v.length; j++){
                if(v[posMax] < v[j]){
                    posMax = j;
                }
            }
            int aux = v[i];
            v[i] = v[posMax];
            v[posMax] = aux;
        }
        System.out.println(Arrays.toString(v));
    }

    //Ejercicio 4.4 INSERCION DIRECTA
    public static void ejercicio4_4(){
        Random random = new Random();
        int[] v = new int[10];
        for(int i = 0; i < v.length; i++){
            v[i] = random.nextInt(1,101);
        }
        System.out.println("Lista de numeros aleatorios: "+ Arrays.toString(v));

        for(int i = 1; i < v.length ; i++){
            int aux = v[i];
            int anterior = i - 1;
            while(anterior >= 0 && v[anterior] > aux){
                v[anterior+1] = v[anterior];
                anterior--;
            }
            v[anterior+1] = aux;
            System.out.println(Arrays.toString(v));
        }
    }

    //Ejercicio 4.5 ORDENAR CADENAS ALFABETICAMENTE
    public static void ejercicio4_5(){
        Scanner sc = new Scanner(System.in);
        String[] nombres = new String[6];
        for(int i = 0; i < nombres.length;i++){
            System.out.print("Ingrese el "+(i+1)+" nombre: ");
            nombres[i] = sc.next();
        }
        System.out.println(Arrays.toString(nombres));

        for(int i = 0; i<nombres.length - 1; i++){
            for(int j = 0; j<nombres.length - 1 - i; j++){
                if(nombres[j].compareToIgnoreCase(nombres[j+1]) > 0){
                    String aux = nombres[j];
                    nombres[j] = nombres[j+1];
                    nombres[j+1] = aux;
                }
            }
        }
        System.out.println(Arrays.toString(nombres));
    }

    //Ejercicio 4. Busqueda binaria vs Busqueda lineal
    public static void ejercicio4_6(){
        int[] v = new int[99];

        for(int i = 0; i< v.length; i++){
            v[i] = (i + 1) * 3;
        }
        System.out.println(Arrays.toString(v));
    }

    public static void ejercicioB_2(){
        Scanner sc = new Scanner(System.in);
        String[] paises = {"Alemania", "Austria", "Bélgica", "Espana", "Francia", "Grecia", 
        "Irlanda", "Italia", "Portugal", "Suecia"}; 
        String[] capitales = {"Berlín", "Viena", "Bruselas", "Madrid", "París", "Atenas", 
        "Dublín", "Roma", "Lisboa", "Estocolmo"}; 

        boolean salir = false;
        int paisE = 0;
        int paisN = 0;
        while(!salir){
            
            System.out.println("Ingrese un pais(fin para acabar):");
            String pais = sc.next();
            if(pais.equals("fin")){
                salir = true;
            }else{
                int izq = 0;
                int der = paises.length - 1;
                
                boolean encontrado = false;
                while(izq<=der && !encontrado){
                    int medio = (izq + der) /2;
                    int comprobacion = paises[medio].compareTo(pais);

                    if(comprobacion == 0){
                        encontrado = true;
                        System.out.println("La capital de "+paises[medio] + " es "+ capitales[medio]);
                        paisE++;
                    }else if(comprobacion < 0){
                        izq = medio + 1;
                    }else if(comprobacion > 0){
                        der = medio - 1;
                    }
                }

                if(!encontrado){
                    System.out.println("No se ha encontrao el pais " + pais);
                    paisN++;
                }
            }
        }
        System.out.println("Se han encontrado "+ paisE + " pais/es "+ " y no se ha/n encontrado "+ paisN);
    }

    //Ejercicio B.3
    public static void ejercicioB_3(){
   
    }
}
