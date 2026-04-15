package main;

public class leon extends mamifero {

    public boolean tieneMelena;

    public leon(String nombre, int edad, double peso, String pelaje, int gestacion, boolean tieneMelena) {
        super(nombre, edad, peso, pelaje, gestacion);
        this.tieneMelena = tieneMelena;
    }

    public void rugir() {
        System.out.println(nombre + " está rugiendo: ¡ROOAARRR!");
    }

    public boolean isTieneMelena() {
        return tieneMelena;
    }

}
