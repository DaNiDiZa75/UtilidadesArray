package MetodosProyecto;

public class BusquedaBinaria {
    public static void main(String[] args) {
        int[] lista = {3,5,7,8,9,10,15,16,17,20,31,43,60,65,77,78};
        int resultado = Busqueda(lista, 16);
        System.out.println("Resultado: " + resultado);
    }

    public static int Busqueda(int[] array, int valor) {
        int izq = 0;
        int der = array.length - 1;

        while (izq <= der) {
            int medio = (izq + der) / 2;

            if (valor == array[medio]) {
                return medio;
            } else if (array[medio] < valor) {
                izq = medio + 1;
            } else {
                der = medio - 1;
            }
        }
        return -1;
    }
}