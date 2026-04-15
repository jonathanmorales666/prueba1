package main;

public class delfin extends mamifero {

    public double velocidad;

    public delfin(String nombre, int edad, double peso, String pelaje, int gestacion, double velocidad) {
        super(nombre, edad, peso, pelaje, gestacion);
        this.velocidad = velocidad;
    }

    public void saltar() {
        System.out.println(nombre + " salta fuera del agua a " + velocidad + " km/h.");
    }

    public double getVelocidad() {
        return velocidad;
    }

}
