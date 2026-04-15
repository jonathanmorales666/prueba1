package main;

public class cuidador {

    public String nombre;
    public String turno;

    public cuidador(String nombre, String turno) {
        this.nombre = nombre;
        this.turno = turno;
    }

    public void alimentar(animal a) {
        System.out.println("Cuidador " + nombre + " (turno " + turno + ") está alimentando a " + a.getNombre() + ".");
    }

    public String getNombre() {
        return nombre;
    }

    public String getTurno() {
        return turno;
    }

}
