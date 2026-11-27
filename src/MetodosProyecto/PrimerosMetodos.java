package MetodosProyecto;

public class PrimerosMetodos {
    public static void main(String[] args) {
        int[] vector1 = {100, 500, 3000, 10};
        System.out.println("Máximo: " + maximo(vector1));
    }

    public static int maximo(int[] v) {
        int maximo = v[0];

        for (int numero : v) { 
            if (numero > maximo) {
                maximo = numero;
            }
        }
        return maximo;
    }
    public static void incremento(int[] vector, int incremento){
        
    }
}