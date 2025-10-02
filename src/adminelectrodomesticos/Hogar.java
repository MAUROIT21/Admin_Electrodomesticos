
package adminelectrodomesticos;

import java.util.ArrayList;
import java.util.Iterator;


public class Hogar implements Iterable<Electrodomestico> {
    
    private ArrayList<Electrodomestico> electrodomesticos;
 
    public Hogar(ArrayList<Electrodomestico> electrodomesticos) { // constructor
        this.electrodomesticos = electrodomesticos;
}

    //Asi retorno la lista y se puede acceder desde afuera, eso es peligroso por los datos.
    /*public ArrayList<Electrodomestico> getElectrodomesticos() {
        return electrodomesticos;
    }*/
    
    //Asi genero una copia de la lista original
    public ArrayList<Electrodomestico> getElectrodomesticos(){
        return new ArrayList <Electrodomestico> (this.electrodomesticos); 
    }

    // Implementación del método iterator para permitir for
    @Override
    public Iterator<Electrodomestico> iterator() {
        return electrodomesticos.iterator();
    }

}
