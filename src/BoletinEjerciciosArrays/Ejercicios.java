package BoletinEjerciciosArrays;


import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Ejercicios {
    public static void main(String[] args) {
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

        //4.2
        //ejercicio4_2();

        //4.3
        //ejercicio4_3();

        //4.5
        //ejercicio4_5();

        //4.7
        //ejercicio4_7();

        //5.5
        //ejercicio5_5();
        
        //5.6
        //ejercicio5_6();

        //6.3
        //ejercicio6_3();

        //6.4
<<<<<<< HEAD
        ejercicio6_4();
=======
        //ejercicio6_4();

        //6.4 clase
        //ejercicio6_4Clase();
>>>>>>> b6d40e28b8647ed9a9fe6ed68234986bcdaae239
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
<<<<<<< HEAD
=======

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

    //Ejercicio 6.3
    public static void ejercicio6_3(){
        Scanner sc = new Scanner(System.in);
        double[][] temp = new double[4][7];

        double suma = 0;
        for(int i = 0; i<temp.length; i++){
            for(int j = 0; j < temp[i].length; j++){
                double t = (Math.round((5 + Math.random() * 30) * 10.0) / 10.0);
                temp[i][j] = t;
                suma += t;
            }

            System.out.print("Semana " + (i + 1) + ": ");
            for(int j = 0; j < temp[i].length; j++){
                System.out.print(temp[i][j] + "\t");
            }

            double mediaSemana = (double) suma/temp[i].length;
                System.out.println(); 
                System.out.println("La media por semana es: "+ mediaSemana);
                System.out.println();
            }
>>>>>>> b6d40e28b8647ed9a9fe6ed68234986bcdaae239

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

<<<<<<< HEAD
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

    //Ejercicio 6.3
    public static void ejercicio6_3(){
        Scanner sc = new Scanner(System.in);
        double[][] temp = new double[4][7];

        double suma = 0;
        for(int i = 0; i<temp.length; i++){
            for(int j = 0; j < temp[i].length; j++){
                double t = (Math.round((5 + Math.random() * 30) * 10.0) / 10.0);
                temp[i][j] = t;
                suma += t;
            }

            System.out.print("Semana " + (i + 1) + ": ");
            for(int j = 0; j < temp[i].length; j++){
                System.out.print(temp[i][j] + "\t");
            }

            double mediaSemana = (double) suma/temp[i].length;
                System.out.println(); 
                System.out.println("La media por semana es: "+ mediaSemana);
                System.out.println();
            }


=======
>>>>>>> b6d40e28b8647ed9a9fe6ed68234986bcdaae239
            String[] diasSem = {"Lunes","Martes","Miercoles","Jueves","Viernes","Sabado","Domingo"};
            //media de dias
            for(int i = 0; i<temp.length; i++){
                double sumaDias = 0;
                for(int j = 0; j< temp[i].length; j++){
                    sumaDias+= temp[i][j];
                }
                double mediaDias = sumaDias/temp[i].length;
                System.out.println("La media de todos los "+diasSem[i] +" es: "+ mediaDias);
            }


        System.out.println("Ponga una temperatura: ");
        double umbral = sc.nextDouble();

        int contadorSup = 0;
        System.out.println("Días que han superado los " + umbral + " ºC:");
        for (int i = 0; i < temp.length; i++) {
            for (int d = 0; d < temp[i].length; d++) {
                if (temp[i][d] > umbral) {
                    contadorSup++;
                    System.out.println("Semana "+(i+1) + ", "+ diasSem[d]+": "+temp[i][d]);
                }
            }
        }
        System.out.println("Dias que superaron la temperatura: " + contadorSup );
            
        }   

    //Ejercicio 6.4
    public static void ejercicio6_4(){
        Scanner sc = new Scanner(System.in);
        
        final int CAPACIDAD = 50;
        String[] codigos = new String[CAPACIDAD];
        String[] nombres = new String[CAPACIDAD];
        double[] precios = new double[CAPACIDAD];
        int[] unidades = new int[CAPACIDAD];
        int ocupados = 0;

        int opcion;

        do {
            System.out.println("\n=== MENÚ GESTIÓN DE INVENTARIO ===");
            System.out.println("1. Alta de producto");
            System.out.println("2. Baja de producto");
            System.out.println("3. Vender producto");
            System.out.println("4. Listar ordenado por nombre");
            System.out.println("5. Avisos de reposición");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    if (ocupados >= CAPACIDAD) {
                        System.out.println("Error: El inventario está lleno.");
                        break;
                    }
                    System.out.print("Introduce el código del producto: ");
                    String nuevoCodigo = sc.nextLine().trim();

                    boolean existe = false;
                    for (int i = 0; i < ocupados; i++) {
                        if (codigos[i].equalsIgnoreCase(nuevoCodigo)) {
                            existe = true;
                            break;
                        }
                    }

                    if (existe) {
                        System.out.println("Error: Ya existe un producto con ese código.");
                    } else {
                        codigos[ocupados] = nuevoCodigo;
                        System.out.print("Introduce el nombre del producto: ");
                        nombres[ocupados] = sc.nextLine();
                        System.out.print("Introduce el precio: ");
                        precios[ocupados] = sc.nextDouble();
                        System.out.print("Introduce las unidades en stock: ");
                        unidades[ocupados] = sc.nextInt();
                        sc.nextLine();

                        ocupados++;
                        System.out.println("¡Producto añadido con éxito!");
                    }
                    break;

                case 2:
                    if (ocupados == 0) {
                        System.out.println("No hay productos en el inventario.");
                        break;
                    }
                    System.out.print("Introduce el código del producto a eliminar: ");
                    String codigoBaja = sc.nextLine().trim();
                    int indiceEncontrado = -1;

                    for (int i = 0; i < ocupados; i++) {
                        if (codigos[i].equalsIgnoreCase(codigoBaja)) {
                            indiceEncontrado = i;
                            break;
                        }
                    }

                    if (indiceEncontrado == -1) {
                        System.out.println("Error: Producto no encontrado.");
                    } else {
                        for (int i = indiceEncontrado; i < ocupados - 1; i++) {
                            codigos[i] = codigos[i + 1];
                            nombres[i] = nombres[i + 1];
                            precios[i] = precios[i + 1];
                            unidades[i] = unidades[i + 1];
                        }
                        codigos[ocupados - 1] = null;
                        nombres[ocupados - 1] = null;
                        precios[ocupados - 1] = 0;
                        unidades[ocupados - 1] = 0;
                        ocupados--;
                        System.out.println("¡Producto eliminado correctamente!");
                    }
                    break;

                case 3:
                    if (ocupados == 0) {
                        System.out.println("No hay productos en el inventario.");
                        break;
                    }
                    System.out.print("Introduce el código del producto a vender: ");
                    String codigoVenta = sc.nextLine().trim();
                    int posVenta = -1;

                    for (int i = 0; i < ocupados; i++) {
                        if (codigos[i].equalsIgnoreCase(codigoVenta)) {
                            posVenta = i;
                            break;
                        }
                    }

                    if (posVenta == -1) {
                        System.out.println("Error: Producto no encontrado.");
                    } else {
                        System.out.print("Introduce la cantidad a vender: ");
                        int cantidad = sc.nextInt();
                        sc.nextLine();

                        if (cantidad <= 0) {
                            System.out.println("Error: La cantidad debe ser mayor que cero.");
                        } else if (unidades[posVenta] < cantidad) {
                            System.out.println("Error: Stock insuficiente. Stock actual: " + unidades[posVenta]);
                        } else {
                            unidades[posVenta] -= cantidad;
                            double importeTotal = cantidad * precios[posVenta];
                            System.out.printf("¡Venta realizada! Importe total: %.2f €\n", importeTotal);
                        }
                    }
                    break;

                case 4:
                    if (ocupados == 0) {
                        System.out.println("El inventario está vacío.");
                        break;
                    }

                    for (int i = 0; i < ocupados - 1; i++) {
                        for (int j = 0; j < ocupados - 1 - i; j++) {
                            if (nombres[j].compareToIgnoreCase(nombres[j + 1]) > 0) {
                                String auxNom = nombres[j];
                                nombres[j] = nombres[j + 1];
                                nombres[j + 1] = auxNom;

                                String auxCod = codigos[j];
                                codigos[j] = codigos[j + 1];
                                codigos[j + 1] = auxCod;

                                double auxPre = precios[j];
                                precios[j] = precios[j + 1];
                                precios[j + 1] = auxPre;

                                int auxUni = unidades[j];
                                unidades[j] = unidades[j + 1];
                                unidades[j + 1] = auxUni;
                            }
                        }
                    }

                    System.out.println("\n--- LISTADO DE PRODUCTOS (ORDENADOS POR NOMBRE) ---");
                    System.out.printf("%-10s %-25s %-10s %-10s\n", "CÓDIGO", "NOMBRE", "PRECIO", "UNIDADES");
                    System.out.println("----------------------------------------------------------");
                    for (int i = 0; i < ocupados; i++) {
                        System.out.printf("%-10s %-25s %-9.2f € %-10d\n", codigos[i], nombres[i], precios[i], unidades[i]);
                    }
                    break;

                case 5:
                    if (ocupados == 0) {
                        System.out.println("El inventario está vacío.");
                        break;
                    }
                    System.out.println("\n--- PRODUCTOS CON STOCK BAJO (< 5 UNIDADES) ---");
                    int contadorBajos = 0;
                    System.out.printf("%-10s %-25s %-10s\n", "CÓDIGO", "NOMBRE", "UNIDADES");
                    System.out.println("--------------------------------------------------");
                    for (int i = 0; i < ocupados; i++) {
                        if (unidades[i] < 5) {
                            System.out.printf("%-10s %-25s %-10d\n", codigos[i], nombres[i], unidades[i]);
                            contadorBajos++;
                        }
                    }
                    if (contadorBajos == 0) {
                        System.out.println("No hay productos que necesiten reposición.");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del inventario...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
<<<<<<< HEAD
=======
    
    //Ejercicio 6.4 Clase
    public static void ejercicio6_4Clase(){
        Scanner sc = new Scanner(System.in);
        String[] codigos = new String[50];
        String[] nombres = new String[50]; 
        double[] precios = new double[50];
        int[] unidades = new int[50];
        int ocupados = 0;

        boolean salir = false;
        do{
            System.out.println("Eliga una Opcion:");
            System.out.println("0. Salir");
            System.out.println("1. Alta del producto");
            System.out.println("2. Baja del producto");
            System.out.println("3. Vender producto ");
            System.out.println("4. Lista ordenada por nombre");
            System.out.println("5. Ver listas");
            
            int opcion = sc.nextInt();
            
            
            switch (opcion) {
                case 0:
                    salir = true;
                    break;
                
                case 1:
                //Alta del producto                      
                    System.out.print("Ingrese el código del producto: ");
                    String codigoProducto = sc.next();
                    

                    if(ocupados == 50){
                        System.out.println("el array está lleno");
                    }else{
                        boolean hayRepetidos = false;

                        for(int i = 0; i< ocupados;i++){
                            if(codigos[i].equalsIgnoreCase(codigoProducto)){
                                hayRepetidos = true;
                            }
                        }
                        //si no hay inserto y si hay paso del tema
                        if(hayRepetidos == true){
                            System.out.println("El elemento esta repetido");

                            
                        }else{
                            System.out.print("Nombre del producto: ");
                            String nombreProducto = sc.next();
                            System.out.print("Precio del producto: ");
                            double precioProducto = sc.nextDouble();
                            System.out.print("Unidades del producto: ");
                            int unidadProducto = sc.nextInt();

                            codigos[ocupados] = codigoProducto;
                            nombres[ocupados] = nombreProducto;
                            precios[ocupados] = precioProducto;
                            unidades[ocupados] = unidadProducto;
                            ocupados++;
                        }
                    }
                
                break;
                case 2:
                //Baja de producto    
                    System.out.print("Ingrese el codigo de un producto que quiera eliminar: ");
                    String BajaProducto = sc.next();
                    int fin = 0;
                    for(int i = 0; i < ocupados; i++){
                        if(BajaProducto == codigos[i]){
                            
                            fin = i;
                            break;
                        }
                    }
                    for(int j = fin; j<ocupados;j++){
                        codigos[j] = codigos[j+1];
                        nombres[j] = nombres[j+1];
                        precios[j] = precios[j+1];
                        unidades[j] = unidades[j+1];
                        
                    }
                    ocupados--;
                break;
                
                case 3:
                //Vender producto
                    System.out.println("Código de producto que quiera vender?");
                    String codigoVender = sc.next();
                    System.out.println("Cantidad a vender?");
                    int cantVender = sc.nextInt();
                    int posVender = -1;
                    for(int i = 0; i < ocupados && posVender == -1; i++){
                        if(codigoVender.equalsIgnoreCase(codigos[i])){
                            posVender = i;
                        }
                    }
                    if(posVender == -1){
                        System.out.println("No existe el producto.");
                    }else if(unidades[posVender] >= cantVender){
                        System.out.println("El importe es" + (cantVender*precios[posVender]));
                        unidades[posVender] = unidades[posVender] - cantVender;
                    }else{
                        System.out.println("No hay suficiente stock");
                    }

                    break;  
                    
                case 4:
                //Lista ordenada por nombre
                    for(int i = 0; i<ocupados;i++){
                        for(int j = 0; j < ocupados - i - 1;j++){
                            if(nombres[j].compareToIgnoreCase(nombres[j+1] ) > 0){
                                
                                String auxNombre = nombres[j];
                                nombres[j] = nombres[j+1];
                                nombres[j+1] = auxNombre;
                                
                                
                                String auxCodigo = codigos[j];
                                codigos[j] = codigos[j+1];
                                codigos[j+1] = auxCodigo;
                                
                                
                                double auxPrecio = precios[j];
                                precios[j] = precios[j+1];
                                precios[j+1] = auxPrecio;
                                
                               
                                int auxUnidad = unidades[j];
                                unidades[j] = unidades[j+1];
                                unidades[j+1] = auxUnidad;
                            }
                        }
                    }
                    System.out.println();
                    System.out.println("Lista ordenada por nombre");
                    System.out.println("\n--- LISTA DE PRODUCTOS ---");
                    if (ocupados == 0) {
                        System.out.println("No hay productos registrados.");
                    } else {
                        for (int i = 0; i < ocupados; i++) {
                            System.out.println("Producto " + (i + 1) + ":");
                            System.out.println("  Código:  " + codigos[i]);
                            System.out.println("  Nombre:  " + nombres[i]);
                            System.out.println("  Precio:  " + precios[i]);
                            System.out.println("  Unidades: " + unidades[i]);
                            System.out.println("-------------------------");
                        }
                    }
                    break;
                
                case 5:
                    System.out.println("\n--- LISTA DE PRODUCTOS ---");
                    if (ocupados == 0) {
                        System.out.println("No hay productos registrados.");
                    } else {
                        for (int i = 0; i < ocupados; i++) {
                            System.out.println("Producto " + (i + 1) + ":");
                            System.out.println("  Código:  " + codigos[i]);
                            System.out.println("  Nombre:  " + nombres[i]);
                            System.out.println("  Precio:  " + precios[i]);
                            System.out.println("  Unidades: " + unidades[i]);
                            System.out.println("-------------------------");
                        }
                    }    
                default:
                    break;
            }
            
            
        }while(!salir);
>>>>>>> b6d40e28b8647ed9a9fe6ed68234986bcdaae239
    }



