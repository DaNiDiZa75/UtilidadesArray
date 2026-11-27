import java.util.Arrays;

public class CopiasArray {
    public static void main(String[] args) {
        int b = 10;
        int a = b;
        b = a;

        System.out.println("El valor de a es: "+a);
        System.out.println("El valor de b es: "+b);

        int[] av = {1,2,3};
        int[] bv = av;

        bv[0] = 99;
        System.out.println("el valor de av es: "+ Arrays.toString(av));
        System.out.println("El valor de bv es: "+ Arrays.toString(bv));

        System.out.println("La lista es: "+ Arrays.toString(av));
        System.out.println("La Copia de la lista es: "+ Arrays.toString(copiaArray(av)));
        //Para comparar Arrays
        System.out.println(Arrays.equals(av, bv));
        
        int[] e1 = {1,2,3};
        int[] e2 = {1,2,3};
        //equals
        System.out.println("Las listas son iguales? "+ equals2(e1, e2));

        //intercambia
        intercambia(e1, 1, 0);
        System.out.println("Los numeros intercambiados son: "+Arrays.toString(e1)); 

        //Burbujas
        int[] v = {5,1,4,2,8};
        burbuja1(v);
        
        
    }

    public static int[] copiaArray(int[] lista){
        int[] lista2 = new int[lista.length];

        for(int i = 0; i<lista.length;i++){
            lista2[i] = lista[i];
        }
        
        return lista2;
    }

    public static Boolean equals2(int[] lista1, int[] lista2){
        int num1 = 0;
        int num2 = 0;

        if(lista1.length != lista2.length){
            return Boolean.FALSE;
        }
        for(int i = 0; i<lista1.length; i++){
            num1 = lista1[i];
            num2 = lista2[i];
            if(num1 != num2){
                return Boolean.FALSE;
            }
        }
        return Boolean.TRUE;
    }

    public static void intercambia(int[] vector, int i, int j){
        int pos1 = vector[i];
        vector[i] = vector[j];
        vector[j] = pos1;
    }
    public static void burbuja1(int[] lista){
        
        for(int i = 0; i<lista.length - 1; i++){
            Boolean hayCambios = Boolean.FALSE;
            for(int j = 0; j <lista.length - 1 - i; j++){
                if(lista[j] > lista[j+1]){
                    intercambia(lista, j, j+1);  
                    hayCambios = Boolean.TRUE;  
                }
                
            }
            if(!hayCambios){
               break; 
            }
            System.out.println("Cada cambio del vector: "+ Arrays.toString(lista));
        }
    }
}
