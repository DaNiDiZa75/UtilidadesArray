package MetodosProyecto;



public class Metodos {
    public static void main(String[] args) {
        int[] notas = {5, 8, 3, 9, 6};
        //E1
        System.out.println("E1: La media es: " + medias(notas));
        //E2
        System.out.println("E2: Hay "+contarPares(notas)+" pares");
        //E3
        System.out.print("E3: Mostrar: "); mostrar(notas);
        //E4
        System.out.println();
        int[] datos = new int[20];
        System.out.print("E4: Lista con numero aleatorios: "); rellenarAleatorio(datos, 5, 23);
        //E5
        System.out.println();
        System.out.print("E5: La lista alreves es: "); mostrar(invertir(notas));
        //E6
        int[] ordenao = {1,2,3,4,5,6};
        System.out.println();
        System.out.println("E6: " + estaOrdenado(ordenao));
        }
    //Ejercicio1
    public static double medias(int[] v){
        int contador = 0;
        int suma = 0;
        for(int i = 0;i<v.length;i++){
            suma += v[i];
            contador++;
        }
        double media = (double) suma/contador;
        return media;
    }
    //Ejercicio2
    public static int contarPares(int[] v){
        int pares = 0;
        for(int i = 0;i<v.length;i++){
            if(v[i] % 2 == 0){
                pares++;
            }
        }
        return pares;
    }
    //Ejercicio3
    public static void mostrar(int[] v){
        
        for(int i = 0;i<v.length;i++){
            if(i > 0){
                System.out.print(" - ");
            }
            System.out.print(v[i]);
            }
        }
    //Ejercicio4
    public static void rellenarAleatorio(int[] v, int min, int max){
        for(int i = 0; i < v.length; i++){
            v[i] = (int) (Math.random() * (max - min + 1)) + min;
            System.out.print(v[i] + " ");
        }
    }
    //Ejercicio5
    public static int[] invertir(int[] v){
        int[] alreves = new int[v.length];
        int principio = 0;
        for (int i = v.length - 1; i >= 0; i--) {
            alreves[principio] = v[i];
            principio++;
        }
        return alreves; 
    }
    //Ejercicio6
    public static boolean estaOrdenado(int[] v){
        boolean orden = true;

        for(int i = 0; i<v.length-1; i++){
            if(v[i] >= v[i+1]){
                orden = false;
            }
            if(i == v.length){
                break;
            }
        }
        return orden;
    }
}

