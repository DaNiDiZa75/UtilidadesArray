

package examengitT;

/**
 *
 * @author Jorge
 */
public class SintonizadorFM {

     // atributos de la clase sintonizador;
	double frecuencia;  

	// constructores  
   SintonizadorFM(){  // constructores  
        frecuencia=80;
    }
    SintonizadorFM( double frecuencia){
        this.frecuencia=frecuencia;
    }

    // ahora vamos a crear los metodos de la clase
    // lo que es capas de hacer, en este caso es subir o bajar la frecuencia 0,5Mhz
    
	double up(){

       if (frecuencia == 108){
           frecuencia = 80;
       }else{ frecuencia = frecuencia + 0.5;}
        return(frecuencia);
    }

    double down(){
    if (frecuencia == 80){
        frecuencia = 108;
    }else{ frecuencia = frecuencia - 0.5;}
    return(frecuencia);
    }
    
    
    void display(){
        System.out.println(" SINTONIZANDO LA FRECUENCIA "+ frecuencia +" MHz");
    }

}


