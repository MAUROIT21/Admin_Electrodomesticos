
package adminelectrodomesticos;

public class Microondas extends Electrodomestico implements Operable{

    public Microondas(String marca, int consumo) {
        super(marca, consumo);
    }

    public void calentarPlato(){
        if (encendido){
            System.out.println("El plato se esta calentando...");
        }
    }

    @Override
    public void encender() {
        super.encendido = true;
            System.out.println("El Microondas esta encendido");
    }

    @Override
    public void apagar() {
         super.encendido = false;
           System.out.println("El Microondas esta apagado");
    }

    @Override
    public void configurar(String modo) {
        if (encendido){
            System.out.println("El microondas esta en modo: -" + modo +"- ");
        }
    }
}
