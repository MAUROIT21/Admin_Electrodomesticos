
package adminelectrodomesticos;


public class Lavarropas extends Electrodomestico implements Operable {

    public Lavarropas(String marca, int consumo) {
        super(marca, consumo);
    }

    @Override
    public void encender() {
        super.encendido = true;
        System.out.println("El lavarropas esta encendido, listo para usarse");
    }

    @Override
    public void apagar() {
        super.encendido = false;
        System.out.println("El lavarropas se apago");
    }

    @Override
    public void configurar(String modo) {
        if (encendido) {
            System.out.println("El lavarropas esta en modo: - " + modo + " -");
        }
    }
 
    public void iniciarLavado(){
        if (encendido){
            System.out.println("Iniciando Lavado");
        }
    }
    
}
