package main;

public class aguila extends ave {

    public String tipoNido;

    public aguila(String nombre, int edad, double peso, double envergadura, boolean puedeVolar, String tipoNido) {
        super(nombre, edad, peso, envergadura, puedeVolar);
        this.tipoNido = tipoNido;
    }

    public void cazar() {
        System.out.println(nombre + " está cazando desde su nido tipo: " + tipoNido + ".");
    }

    public String getTipoNido() {
        return tipoNido;
    }

}
