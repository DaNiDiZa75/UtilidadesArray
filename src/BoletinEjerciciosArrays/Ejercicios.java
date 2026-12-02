package BoletinEjerciciosArrays;


import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Ejercicios {
    public static void main(String[] args) {

        //1.1
        //ejercicio1_1();

        //1.2
        ejercicio1_2();

        //ejercicio
        //2.5
        //ejercicio2_5();

        //3.1
        //ejercicio3_1();

        //3.2
        //ejercicio3_2();

        //3.3
        //ejercicio3_3();

        //3.4
        //ejercicio3_4();

        //3.6
        //ejercicio3_6();

        //4.1
        //ejercicio4_1();
        //4.2
        //ejercicio4_2();

        //4.3
        //ejercicio4_3();

        //4.5
        //ejercicio4_5();

        //4.6
        //ejercicio4_6();
        //4.7
        //ejercicio4_7();

        //5.5
        //ejercicio5_5();
        //5.6
        //ejercicio5_6();
    }
    //Ejercicio 1.1
    public static void ejercicio1_1(){

        int[] lista = new int[11];
        for(int i = 1; i<lista.length;i++){
            lista[i] = i;
            System.out.print(lista[i]+",");
        }
    }

    //Ejercicio 1.2
    public static void ejercicio1_2(){
        Scanner sc = new  Scanner(System.in);
        int[] lista = new int[6];
        for(int i = 0; i<lista.length;i++){
            System.out.println("Introduzca el numero "+ i+":");
            int n = sc.nextInt();
            lista[i]
        }
    }
    //Ejercicio 2.5
    public static void ejercicio2_5(){
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int N = 0;
        do{
            System.out.println("Introduce un tamaño N (mayor que 0): ");
            N = sc.nextInt();
            
        }while(N <= 0);

        //Lista aleatoria
        int[] lista = new int[N];
        for(int i = 0; i<lista.length; i++){
            lista[i] = random.nextInt(1,51);
        }
        System.out.println(Arrays.toString(lista));
        //lista invertida
        int aux = 0;
        for(int i = 0;i<lista.length / 2;i++){
            aux = lista[i];
            lista[i] = lista[lista.length -1 - i];
            lista[lista.length -1 - i] = aux;
            
        }
        System.out.println(Arrays.toString(lista));
        sc.close();
    }

    //Ejercicio 3.1
    public static void ejercicio3_1(){
            int[] lista = {10, 20, 30, 40, 50, 60, 0, 0, 0, 0}; 
            int ocupados = 6;
            Scanner sc = new Scanner(System.in);

            System.out.print("Dame un valor: ");
            int valor = sc.nextInt();
            
            System.out.print("Dame una posicion: ");
            int pos = sc.nextInt();

            if (ocupados == lista.length || pos < 0 || pos > ocupados) {
                System.out.println("Error: la lista está completa o la posición es inválida");
            } else {
                for (int i = ocupados; i > pos; i--) {
                    lista[i] = lista[i - 1];
                }
                lista[pos] = valor;
                ocupados++;
   
            }
            System.out.println(Arrays.toString(lista));
            sc.close();
    }

    //Ejercicio 3.2
    public static void ejercicio3_2(){
        int[] lista = {10, 20, 30, 40, 50, 60, 0, 0, 0, 0}; 
        System.out.println(Arrays.toString(lista));
        int ocupados = 6;
        Scanner sc = new Scanner(System.in);

        System.out.print("Dame una posicion: ");
        int pos = sc.nextInt();

        if (ocupados == 0 || pos < 0 || pos >= ocupados) {
            System.out.println("Error: la lista está vacía o la posición es inválida");
        } else {
            for (int i = pos; i < ocupados - 1; i++) {
                lista[i] = lista[i + 1];
            }
            lista[ocupados - 1] = 0;
            ocupados--;
        }
        System.out.println(Arrays.toString(lista));
        sc.close();
    }

    //Ejercicio 3.3
    public static void ejercicio3_3(){
        int[] lista = {4, 7, 2, 7, 9, 7, 1, 5, 7, 3, 0, 0};
        System.out.println(Arrays.toString(lista));
        int ocupados = 10;
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Elige:\n 1. Version A\n 2. Version B\n");
        int numero = sc.nextInt();
        if(numero == 1){
            //Version A
            boolean encontrado = false;
            System.out.println("Que valor queires eliminar?");
            int eliminar = sc.nextInt();
            for(int i = 0;i<lista.length;i++){
                if(lista[i] == eliminar){
                    encontrado = true;
                    lista[i] = 0;
                    break;
                }
            }
            if (!encontrado) {
                System.out.println("Aviso: El número " + eliminar + " no se encuentra en la lista.");
            }else{
                System.out.println(Arrays.toString(lista));
            }
        }else if(numero == 2){
            //Version A
            boolean encontrado = false;
            int contador = 0;
            System.out.println("Que valor queires eliminar?");
            int eliminar = sc.nextInt();
            for(int i = 0;i<lista.length;i++){
                if(lista[i] == eliminar){
                    encontrado = true;
                    lista[i] = 0;
                    contador++;

                }
            }
            if (!encontrado) {
                System.out.println("Aviso: El número " + eliminar + " no se encuentra en la lista.");
            }else{
                System.out.println(Arrays.toString(lista));
                System.out.println("Total de elementos eliminados: "+ contador);
            }

        }
    }

    //Ejercicio 3.4
    public static void ejercicio3_4(){
        int[] lista = new int[10];
        int ocupados = 0;

        Scanner sc = new Scanner(System.in);
        Boolean salir = Boolean.FALSE;

        do{
           

            System.out.println("Numeros enteros positivos? (-1 para salir): ");
            int n = sc.nextInt();
            if (n == -1) {
                salir = true; 
            } else if (n > 0) {
                lista[ocupados] = n;
                ocupados++;
            } else {
                System.out.println("Aviso: El número debe ser positivo.");
            }
        }while(!salir && ocupados < 10);
        System.out.println(Arrays.toString(lista));
        burbujaMejorada(lista);
    }

    //Ejercicio 3.6
    public static void ejercicio3_6(){
        Scanner sc = new Scanner(System.in);
        String[] producto = {"Teclado","Ratón","Cascos","Cables","Pantalla"};
        double[] precios = {50.96,40.99,30.00,5.50,100.59};
        int[] stock = {10,9,15,4,3};

        int ocupados = 5;

        //Mostrar
        System.out.printf("%-16s %-10s %s%n","PRODUCTO","PRECIO","STOCK");
        System.out.println("-".repeat(34));
        for(int i =0; i<producto.length;i++){
            System.out.printf("%-16s %-10s %s%n",producto[i],precios[i],stock[i]);
        }

        //Pedir
        System.out.print("Eliga un producto: ");
        String productoUsuario = sc.next().toUpperCase();

        switch (productoUsuario) {
            case "TECLADO":
                System.out.println("Producto: "+producto[0]+ " Stock: "+ stock[0]);
                break;
            case "RATÓN":
                System.out.println("Producto: "+producto[1]+ " Stock: "+ stock[1]);
                break;
            case "CASCOS":
                System.out.println("Producto: "+producto[2]+ " Stock: "+ stock[2]);
                break;
            case "CABLES":
                System.out.println("Producto: "+producto[3]+ " Stock: "+ stock[3]);
                break;
            case "PANTALLA":
                System.out.println("Producto: "+producto[4]+ " Stock: "+ stock[4]);
                break;
        
            default:
                break;
        }
        System.out.println();
        //Mostrar producto mas caro
        System.out.println("Producto mas caro: "+ producto[4] + "    Producto menor stock: "+ producto[4]);
        //Calcular
        double valoracion = 0;
        for(int i = 0; i<producto.length;i++){
            valoracion = precios[i]+stock[i];
        }
        System.out.println("Valoracion economica "+valoracion);
    }
    public static void intercambia(int[] vector, int i, int j){
        int pos1 = vector[i];
        vector[i] = vector[j];
        vector[j] = pos1;
    }
    public static void burbujaMejorada(int[] v) {
        int comparaciones = 0;
        int intercambios = 0;

        for (int i = 0; i < v.length - 1; i++) {
            boolean hayCambios = false;
            
            for (int j = 0; j < v.length - 1 - i; j++) {
                comparaciones++; 
                if (v[j] > v[j + 1]) {
                    intercambia(v, j, j + 1);
                    intercambios++;
                    hayCambios = true;
                }
            }
            
            if (!hayCambios) {
                break; 
            }
        }

        System.out.println("Array final: " + Arrays.toString(v));
        System.out.println("Comparaciones realizadas: " + comparaciones);
        System.out.println("Intercambios realizados: " + intercambios);
    }

    //Ejercicio 4.1
    public static void ejercicio4_1(){
        int[] v = {5, 1, 4, 2, 8, 7, 3, 6}; 
        System.out.println("Inicial: "+ Arrays.toString(v));

        for (int i = 0; i < v.length - 1; i++) {
            boolean hayCambios = false;
            for (int j = 0; j < v.length - 1 - i; j++) {
                if (v[j] > v[j + 1]) {
                    intercambia(v, j, j + 1);
                    hayCambios = true;
                    
                }
            }
            if (!hayCambios) {
                break; 
            }
            System.out.println("Pasada"+ (i+1)+": "+ Arrays.toString(v));
           
        }
    }

    //Ejercicio 4.2
    public static void ejercicio4_2() {
        int[] ordenado = {1, 2, 3, 4, 5, 6, 7, 8};
        int[] invertido = {8, 7, 6, 5, 4, 3, 2, 1};

        System.out.println("--- CASO 1: ARRAY YA ORDENADO ---");
        burbujaMejorada(ordenado);

        System.out.println("\n--- CASO 2: ARRAY INVERTIDO ---");
        burbujaMejorada(invertido);
    }
    
    //Ejercicio 4.3
    public static void ejercicio4_3(){
        int[] v = new int[10];
        Random random = new Random();

        for (int i = 0; i < v.length; i++) {
            v[i] = random.nextInt(1, 101);
        }

        System.out.println("Original: " + Arrays.toString(v));

        for (int i = 0; i < v.length - 1; i++) {
            int posMax = i;

            for (int j = i + 1; j < v.length; j++) {
                if (v[j] > v[posMax]) {
                    posMax = j;
                }
            }

            if (posMax != i) {
                intercambia(v, i, posMax);
            }
        }

        System.out.println("Ordenado: " + Arrays.toString(v));
    }
    
    //Ejercicio 4.5
    public static void ejercicio4_5(){
        Scanner sc = new Scanner(System.in);
        String[] nombres = new String[6];

        for (int i = 0; i < nombres.length; i++) {
            System.out.print("Introduce el nombre " + (i + 1) + ": ");
            nombres[i] = sc.nextLine();
        }

        for (int i = 0; i < nombres.length - 1; i++) {
            boolean hayCambios = false;

            for (int j = 0; j < nombres.length - 1 - i; j++) {
                if (nombres[j].compareToIgnoreCase(nombres[j + 1]) > 0) {
                    String aux = nombres[j];
                    nombres[j] = nombres[j + 1];
                    nombres[j + 1] = aux;
                    hayCambios = true;
                }
            }

            if (!hayCambios) {
                break;
            }
        }

        System.out.println("Nombres ordenados: " + Arrays.toString(nombres));
        sc.close();
    }

    //Ejercicio 4.6
    public static void ejercicio4_6(){
        Scanner sc = new Scanner(System.in);
        int[] lista = new int[100];
        for (int i = 0; i < lista.length; i++) {
            lista[i] = (i + 1) * 3;
        }
        System.out.println("Eliga un numero: ");
        int N = sc.nextInt();

        int inicio = 0;
        int finaal = lista.length - 1 ;
        int indice = -1;
        

        for(int i = 0;i<lista.length;i++){
            int medio = inicio + (finaal - inicio) / 2;
            //binaria
            if(N == lista[medio]){
                indice = medio;
                System.out.println("Numero encontrado");
                System.out.println("indice: "+indice+" iteracciones: "+ (i+1));
                break;
            }else if(N < lista[medio]){
                finaal = medio -1;
            }else{
                inicio = medio + 1;
            }          
        } //Hacerlo con while


    }
    //Ejercicio 4.7
    public static void ejercicio4_7(){    
    }

    //Ejercicio 5.5
    public static void ejercicio5_5(){
        int[][] m = new int[5][5];
        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                m[i][j] = random.nextInt(1, 51);
                System.out.printf("%-4d", m[i][j]);
            }
            System.out.println();
        }

        System.out.print("Introduce un número a buscar: ");
        int buscado = sc.nextInt();
        boolean encontrado = false;

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if (m[i][j] == buscado) {
                    System.out.println("Encontrado en (" + i + ", " + j + ")");
                    encontrado = true;
                }
            }
        }

        if (!encontrado) {
            System.out.println("El número " + buscado + " no aparece en la matriz.");
        }

        int max = m[0][0];
        int filaMax = 0;
        int colMax = 0;

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if (m[i][j] > max) {
                    max = m[i][j];
                    filaMax = i;
                    colMax = j;
                }
            }
        }

        System.out.println("Valor máximo: " + max + " en la posición (" + filaMax + ", " + colMax + ")");
        sc.close();
    }
    
    //Ejercicio 5.6
    public static void ejercicio5_6(){
        String[] vendedores = {"Ana", "Luis", "Marta", "Carlos"};
        double[][] ventas = new double[4][6];
        Random random = new Random();
        
        for(int i = 0;i<vendedores.length;i++){
            for (int j = 0; j < ventas[i].length; j++) {  
                ventas[i][j] = random.nextDouble(500, 2001);
            }
        }
        //total ventas
        for(int i = 0; i<ventas.length;i++){
            double suma = 0;
            for(int j = 0;j<ventas[i].length;j++){
                suma += ventas[i][j];
            }
            System.out.println("Total de "+vendedores[i]+": "+ suma );
        }
        //total facturado
        double maxMes = 0;
        int mejorMes = 0;
        for (int j = 0; j < ventas[0].length; j++) {
            double sumaMes = 0;
            for (int i = 0; i < ventas.length; i++) {
                sumaMes += ventas[i][j];
            }
            System.out.println("Total Mes "+ (j + 1) + sumaMes);

            if (sumaMes > maxMes) {
                maxMes = sumaMes;
                mejorMes = j + 1; // +1 porque los meses van del 1 al 6, no del 0 al 5
            }
        
        }
        System.out.println("El mejor mes fue el Mes " + mejorMes + " con " + maxMes + "€ facturados.");
       
        int superan5000 = 0;

        for (int i = 0; i < ventas.length; i++) {
            double suma = 0;
            for (int j = 0; j < ventas[i].length; j++) {
                suma += ventas[i][j];
            }
            System.out.println("Total de " + vendedores[i] + ": " + suma + "€");

            if (suma > 5000) {
                superan5000++;
            }
        }

        System.out.println("Comerciales que han superado los 5.000,00€: " + superan5000);
    }
}

