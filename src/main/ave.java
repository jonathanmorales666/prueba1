package main;

public class ave extends animal {

    public double envergadura;
    public boolean puedeVolar;

    public ave(String nombre, int edad, double peso, double envergadura, boolean puedeVolar) {
        super(nombre, edad, peso);
        this.envergadura = envergadura;
        this.puedeVolar = puedeVolar;
    }

    public void volar() {
        if (puedeVolar) {
            System.out.println(nombre + " está volando con una envergadura de " + envergadura + " cm.");
        } else {
            System.out.println(nombre + " no puede volar.");
        }
    }

    public double getEnvergadura() {
        return envergadura;
    }

    public boolean isPuedeVolar() {
        return puedeVolar;
    }

}
