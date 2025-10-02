
package adminelectrodomesticos;


public abstract class Electrodomestico implements Operable, Comparable<Electrodomestico> {

    protected String marca;
    protected int consumo;
    protected boolean encendido;

    public Electrodomestico(String marca, int consumo) {
        this.marca = marca;
        this.consumo = consumo;
        this.encendido = false;
    }

    public String getMarca() {
        return marca;
    }

    public int getConsumo() {
        return consumo;
    }

    public boolean isEncendido() {
        return encendido;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setConsumo(int consumo) {
        this.consumo = consumo;
    }

    public void setEncendido(boolean encendido) {
        this.encendido = encendido;
    }
    
    public void mostrarEstado(){
        if (encendido){
            System.out.println("El Electrodomestico esta encendido");
        } else if (!encendido) {
            System.out.println("El Electrodomestivo esta apagado");
        }
        
    }

    @Override
    public int compareTo(Electrodomestico electrodomestico) {
        int resultado;
        resultado = this.marca.compareTo(electrodomestico.marca); // primero comparo los strings.
        if (resultado == 0){
            resultado = Integer.compare(this.consumo, electrodomestico.consumo); // luego por consumo.
            
        }
        return resultado;
    }
    
    
    // los metodos de Operable se implementan en las clases hijas.

    @Override
    public String toString() {
        return "Electrodomestico{" + "marca=" + marca + ", consumo=" + consumo + '}';
    }
}
