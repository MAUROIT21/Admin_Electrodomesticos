
package adminelectrodomesticos;

import java.util.ArrayList;
import java.util.Collections;

public class AdminElectrodomesticos {

 
    public static void main(String[] args) {

        Microondas m1 = new Microondas("ATMA", 1800);
        AireAcondicionado a1 = new AireAcondicionado("LG", 1200);
        Lavarropas l1 = new Lavarropas("Gafa", 2500);
        Microondas m2 = new Microondas("Whirlpool", 1300);
        AireAcondicionado a2 = new AireAcondicionado("Samsung", 5800);
        Lavarropas l2 = new Lavarropas("TopHouse", 2250);
        
        ArrayList <Electrodomestico> electrodomesticos = new ArrayList<>();
        
        electrodomesticos.add(m1);
        electrodomesticos.add(a1);
        electrodomesticos.add(l1);
        electrodomesticos.add(m2);
        electrodomesticos.add(a2);
        electrodomesticos.add(l2);

        Collections.sort(electrodomesticos);
        
        Hogar h1 = new Hogar(electrodomesticos);
        
        /*
        for (Electrodomestico item : h1.electrodomesticos) { // asi si, pero con la variable electrodomesticos de h1 en "protected". Si esta "private" no se puede recorrer
            System.out.println(item);
        }*/
        /* Opcion 1) de recorrer el Array directamente (porque Array List electrodomesticos ya tiene iterator() por defecto, porque es una coleccion)
        for (Electrodomestico item : electrodomesticos){
            System.out.println(item);
        }
        */
        // PERO Para recorrer h1 necesito implementar Itarable en su clase, y su iterator() porque NO es una coleccion como electrodomesticos, es una instancia de clase.
    
        for (Electrodomestico item : h1){
            System.out.println(item);
        }
    }
    
}
