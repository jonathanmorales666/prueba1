package main;

public class mamifero extends animal {

    public String pelaje;
    public int gestacion;

    public mamifero(String nombre, int edad, double peso, String pelaje, int gestacion) {
        super(nombre, edad, peso);
        this.pelaje = pelaje;
        this.gestacion = gestacion;
    }

    public void amamantar() {
        System.out.println(nombre + " está amamantando a sus crías.");
    }

    public String getPelaje() {
        return pelaje;
    }

    public int getGestacion() {
        return gestacion;
    }

}
