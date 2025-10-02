
package adminelectrodomesticos;


public class AireAcondicionado extends Electrodomestico implements Operable{
    
    protected int temperatura;

    public AireAcondicionado(String marca, int consumo) {
        super(marca, consumo);
        this.temperatura = 24;
    }
    
    public void cambiarTemperatura(int temp_nueva){
        if (encendido) {
            this.temperatura = temp_nueva;
            System.out.println("La temperatura seteada en: " + temp_nueva + " °C ");
        }
    }

    @Override
    public void encender() {
        super.encendido = true;
        System.out.println("El aire acondicionado esta encendido");
    }

    @Override
    public void apagar() {
        super.encendido = false;
        System.out.println("El aire acondicionado esta apagado");
    }

    @Override
    public void configurar(String modo) {
         System.out.println("El Aire Acondicionado esta en modo: -" + modo +"- ");
    }
    
    
    
}
