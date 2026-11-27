package MetodosProyecto;

public class UtilidadesArray {
    public static void main(String[] args) {
        String[] lista = {"Daniel","Juan","Pablo","Alberto","Julia","Pedro"};
        int[] lista2 = {1,2,3,4,5,6,7,8,9,1,1};
        int resultado = posicion(lista,"Alberto");
        System.out.println(resultado);
        int conta = busquedalineal(lista2,1);
        System.out.println("El numero aparece "+ conta);
        int conta2 = busquedalinealutima(lista2,1);
        System.out.println("Ultima posicion de mi numero "+ conta2);
    }
    public static int posicion(String[] cadena, String buscar){
        for (int i = 0; i < cadena.length; i++) {
            if (cadena[i].equals(buscar)) {
                return i;
            }
        }
        return -1;
    }

    public static int busquedalineal(int[] lista, int numero){
        int cont = 0;
        for(int i:lista){
            if(i == numero){
                cont++;
            }
        }
        return cont;
    }
    public static int busquedalinealutima(int[] lista, int numero){
        int cont = 0;
        for(int i = 0; i<lista.length;i++){
            if(lista[i] == numero){
                cont = i;
            }
        }
        return cont;
    }
}
