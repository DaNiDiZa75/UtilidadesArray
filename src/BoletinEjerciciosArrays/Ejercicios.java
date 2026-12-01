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

        //3.6
        ejercicio3_6();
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
            System.out.printf("%-16s %6.2f € %8d%n", producto[i], precios[i], stock[i]);
        }

        
        


    }

}

