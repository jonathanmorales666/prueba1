package main;

public class habitat {

    public String tipo;
    public double superficie;

    public habitat(String tipo, double superficie) {
        this.tipo = tipo;
        this.superficie = superficie;
    }

    public void describirClima() {
        System.out.println("El habitat de tipo '" + tipo + "' tiene una superficie de " + superficie + " m2.");
    }

    public String getTipo() {
        return tipo;
    }

    public double getSuperficie() {
        return superficie;
    }

}
