import java.util.ArrayList;


public class ClassArrayList {
    public static void main(String[] args) {
        String[] alumnos = new String[3];
        alumnos[0] = "Juan";
        alumnos[1] = "Maria";
        alumnos[2] = "Pepe";
        //alumnos[3] = "Lucia"; //No se podria añadir

        //ArrayList
        ArrayList<String> arrayListAlum = new ArrayList<>();
        /*
        int --> Integer
        long --> Long
        boolean --> Boolean
        char --> Character 
        */
        
        arrayListAlum.add("Maria");
        arrayListAlum.add("Pepe");
        arrayListAlum.add("Juan");
        arrayListAlum.add("Lucia");

        //Sirve para contar cuantos elementos tiene mi array
        System.out.println(arrayListAlum.size());
        

        //metodo para acceder obtener valores .get(posicion)
        System.out.println(arrayListAlum.get(0));
        System.out.println(arrayListAlum);

        //Sirve para modificar un elemento de array .set(indice, valor)
        arrayListAlum.set(3,"Rocio");
        System.out.println(arrayListAlum);

        //Sirve para borrar elemento .remove(posicion)
        System.out.println(arrayListAlum.remove("Juan"));
        System.out.println(arrayListAlum.remove(0));
        System.out.println(arrayListAlum);

        arrayListAlum.add("Maria");
        arrayListAlum.add("Pepe");
        arrayListAlum.add("Juan");
        arrayListAlum.add("Lucia");

        //preguntar si contiene .contains(valor)
        System.out.println(arrayListAlum.contains("Lucas"));
        arrayListAlum.add("Lucas");
        System.out.println(arrayListAlum.contains("Lucas"));
        
        //preguntar en que posicion esta .indexOf(valor)
        System.out.println(arrayListAlum.indexOf("Lucas"));



        /*ArrayList<Integer> ejercicio = new ArrayList<>();
        ejercicio.add(0);
        ejercicio.add(3);
        ejercicio.add(9);
        ejercicio.add(-3);
        ejercicio.add(8);
        ejercicio.add(10);
        System.out.println(ejercicio);

        ejercicio.set(2,5);
        System.out.println(ejercicio);
        ejercicio.remove(2);
        System.out.println(ejercicio);
        ejercicio.remove(Integer.valueOf(3));
        System.out.println(ejercicio);

        String[] cosas = {"libro", "estuche", "agua", "bocadillo"};
        ArrayList<String> mochila = new ArrayList<>();

        for(String g: cosas){
            mochila.add(g);
        }

        System.out.println(mochila.size());
        mochila.set(2, "zumo");
        mochila.remove(0);
        mochila.add(1,"portatil");
        System.out.println("La lista es: "+mochila+ ", y su tamaño es "+ mochila.size());*/

        //Ejercicio
        System.out.println();
        System.out.println();
        ArrayList<Integer> notas = new ArrayList<>();
        notas.add(1);
        notas.add(2);
        notas.add(7);
        notas.add(4);
        notas.add(9);
        notas.add(6);
        notas.add(10);
        notas.add(3);

        for(int i = 0; i<notas.size();i++){
            System.out.println(notas.get(i) + " " + notas.indexOf(notas.get(i)));
        }
        System.out.println();
        int suma = 0;
        
        for(Integer i: notas){
            suma += i;
            
        }
        double media = (double) suma/notas.size();
        System.out.println(media);
        
        for(int i = 0;i<notas.size();i++){
            if(notas.get(i) >= 5){
                System.out.println(notas.get(i));
            }
        }


        
    }
}
