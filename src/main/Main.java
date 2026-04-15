package main;

import java.util.Scanner;

public class Main {

    static Scanner teclado = new Scanner(System.in);

    // Arreglos de objetos del zoologico
    static animal[] animales = new animal[20];
    static habitat[] habitats = new habitat[10];
    static cuidador[] cuidadores = new cuidador[10];
    static int totalAnimales = 0;
    static int totalHabitats = 0;
    static int totalCuidadores = 0;

    public static void main(String[] args) {
        CargarDatosEjemplo();
        Menu();
    }

    public static void CargarDatosEjemplo() {
        // Mamiferos
        animales[totalAnimales++] = new leon("Simba", 5, 180.0, "dorado", 110, true);
        animales[totalAnimales++] = new leon("Nala", 4, 130.0, "beige", 110, false);
        animales[totalAnimales++] = new delfin("Flipper", 6, 85.0, "liso", 12, 40.0);
        animales[totalAnimales++] = new delfin("Boto", 3, 70.0, "liso", 12, 35.5);
        // Aves
        animales[totalAnimales++] = new aguila("Zeus", 7, 6.5, 220.0, true, "Rupestre");
        animales[totalAnimales++] = new aguila("Hera", 5, 5.8, 200.0, true, "Arboreo");
        animales[totalAnimales++] = new ave("Pinguino", 2, 4.0, 30.0, false);

        // Habitats
        habitats[totalHabitats++] = new habitat("Sabana", 5000.0);
        habitats[totalHabitats++] = new habitat("Oceanico", 8000.0);
        habitats[totalHabitats++] = new habitat("Montanoso", 3500.0);

        // Cuidadores
        cuidadores[totalCuidadores++] = new cuidador("Carlos", "Manana");
        cuidadores[totalCuidadores++] = new cuidador("Maria", "Tarde");
        cuidadores[totalCuidadores++] = new cuidador("Luis", "Noche");
    }

    public static void Menu() {
        System.out.println("\n***** ZOOLOGICO - MENU PRINCIPAL *****");
        System.out.println("1. Ver todos los animales");
        System.out.println("2. Agregar animal");
        System.out.println("3. Ver habitats");
        System.out.println("4. Ver cuidadores");
        System.out.println("5. Simular acciones de animales");
        System.out.println("6. Asignar cuidador a animal");
        System.out.println("7. Salir");
        System.out.print("  >. Ingrese su opcion: ");
        int opcion = teclado.nextInt();
        switch (opcion) {
            case 1:
                MostrarAnimales();
                Menu();
                break;
            case 2:
                AgregarAnimal();
                Menu();
                break;
            case 3:
                MostrarHabitats();
                Menu();
                break;
            case 4:
                MostrarCuidadores();
                Menu();
                break;
            case 5:
                SimularAcciones();
                Menu();
                break;
            case 6:
                AsignarCuidador();
                Menu();
                break;
            case 7:
                Salir();
                break;
            default:
                System.out.println(" La opcion no existe.");
                Menu();
                break;
        }
    }

    public static void MostrarAnimales() {
        System.out.println("\n*** Listado de Animales ***");
        if (totalAnimales == 0) {
            System.out.println(" No hay animales registrados.");
            return;
        }
        for (int i = 0; i < totalAnimales; i++) {
            animal a = animales[i];
            System.out.println("\n[" + (i + 1) + "] Nombre  : " + a.getNombre());
            System.out.println("     Edad    : " + a.getEdad() + " anios");
            System.out.println("     Peso    : " + a.getPeso() + " kg");
            System.out.println("     Tipo    : " + a.getClass().getSimpleName());

            if (a instanceof leon) {
                leon l = (leon) a;
                System.out.println("     Pelaje  : " + l.getPelaje());
                System.out.println("     Melena  : " + (l.isTieneMelena() ? "Si" : "No"));
            } else if (a instanceof delfin) {
                delfin d = (delfin) a;
                System.out.println("     Velocidad: " + d.getVelocidad() + " km/h");
            } else if (a instanceof aguila) {
                aguila ag = (aguila) a;
                System.out.println("     Envergad.: " + ag.getEnvergadura() + " cm");
                System.out.println("     Nido    : " + ag.getTipoNido());
            } else if (a instanceof ave) {
                ave av = (ave) a;
                System.out.println("     Envergad.: " + av.getEnvergadura() + " cm");
                System.out.println("     Vuela   : " + (av.isPuedeVolar() ? "Si" : "No"));
            }
        }
    }

    public static void AgregarAnimal() {
        System.out.println("\n*** Agregar Animal ***");
        System.out.println("Tipo de animal:");
        System.out.println("1. Leon");
        System.out.println("2. Delfin");
        System.out.println("3. Aguila");
        System.out.println("4. Ave generica");
        System.out.print("  >. Ingrese opcion: ");
        int tipo = teclado.nextInt();

        System.out.print("  >. Nombre: ");
        String nombre = teclado.next();
        System.out.print("  >. Edad: ");
        int edad = teclado.nextInt();
        System.out.print("  >. Peso (kg): ");
        double peso = teclado.nextDouble();

        if (totalAnimales >= animales.length) {
            System.out.println(" No hay espacio para mas animales.");
            return;
        }

        switch (tipo) {
            case 1:
                System.out.print("  >. Pelaje: ");
                String pelaje = teclado.next();
                System.out.print("  >. Gestacion (dias): ");
                int gestacion = teclado.nextInt();
                System.out.print("  >. Tiene melena? (1=Si / 0=No): ");
                boolean melena = teclado.nextInt() == 1;
                animales[totalAnimales++] = new leon(nombre, edad, peso, pelaje, gestacion, melena);
                System.out.println(" Leon '" + nombre + "' agregado correctamente.");
                break;
            case 2:
                System.out.print("  >. Velocidad (km/h): ");
                double velocidad = teclado.nextDouble();
                animales[totalAnimales++] = new delfin(nombre, edad, peso, "liso", 12, velocidad);
                System.out.println(" Delfin '" + nombre + "' agregado correctamente.");
                break;
            case 3:
                System.out.print("  >. Envergadura (cm): ");
                double envAguila = teclado.nextDouble();
                System.out.print("  >. Tipo de nido: ");
                String nido = teclado.next();
                animales[totalAnimales++] = new aguila(nombre, edad, peso, envAguila, true, nido);
                System.out.println(" Aguila '" + nombre + "' agregada correctamente.");
                break;
            case 4:
                System.out.print("  >. Envergadura (cm): ");
                double envAve = teclado.nextDouble();
                System.out.print("  >. Puede volar? (1=Si / 0=No): ");
                boolean vuela = teclado.nextInt() == 1;
                animales[totalAnimales++] = new ave(nombre, edad, peso, envAve, vuela);
                System.out.println(" Ave '" + nombre + "' agregada correctamente.");
                break;
            default:
                System.out.println(" Opcion no valida.");
                break;
        }
    }

    public static void MostrarHabitats() {
        System.out.println("\n*** Listado de Habitats ***");
        for (int i = 0; i < totalHabitats; i++) {
            habitat h = habitats[i];
            System.out.println("[" + (i + 1) + "] Tipo: " + h.getTipo() + "  |  Superficie: " + h.getSuperficie() + " m2");
            h.describirClima();
        }
    }

    public static void MostrarCuidadores() {
        System.out.println("\n*** Listado de Cuidadores ***");
        for (int i = 0; i < totalCuidadores; i++) {
            cuidador c = cuidadores[i];
            System.out.println("[" + (i + 1) + "] Nombre: " + c.getNombre() + "  |  Turno: " + c.getTurno());
        }
    }

    public static void SimularAcciones() {
        System.out.println("\n*** Simulacion de Acciones ***");
        System.out.println("Seleccione un animal:");
        for (int i = 0; i < totalAnimales; i++) {
            System.out.println("[" + (i + 1) + "] " + animales[i].getNombre() + " (" + animales[i].getClass().getSimpleName() + ")");
        }
        System.out.print("  >. Ingrese numero de animal: ");
        int idx = teclado.nextInt() - 1;

        if (idx < 0 || idx >= totalAnimales) {
            System.out.println(" Animal no encontrado.");
            return;
        }

        animal a = animales[idx];
        System.out.println("\nAcciones disponibles para " + a.getNombre() + ":");
        System.out.println("1. Comer");

        if (a instanceof mamifero) {
            System.out.println("2. Amamantar");
        }
        if (a instanceof leon) {
            System.out.println("3. Rugir");
        }
        if (a instanceof delfin) {
            System.out.println("3. Saltar");
        }
        if (a instanceof ave) {
            System.out.println("2. Volar");
        }
        if (a instanceof aguila) {
            System.out.println("3. Cazar");
        }

        System.out.print("  >. Ingrese accion: ");
        int accion = teclado.nextInt();

        switch (accion) {
            case 1:
                a.comer();
                break;
            case 2:
                if (a instanceof mamifero) {
                    ((mamifero) a).amamantar();
                } else if (a instanceof ave) {
                    ((ave) a).volar();
                } else {
                    System.out.println(" Accion no disponible.");
                }
                break;
            case 3:
                if (a instanceof leon) {
                    ((leon) a).rugir();
                } else if (a instanceof delfin) {
                    ((delfin) a).saltar();
                } else if (a instanceof aguila) {
                    ((aguila) a).cazar();
                } else {
                    System.out.println(" Accion no disponible.");
                }
                break;
            default:
                System.out.println(" Accion no valida.");
                break;
        }
    }

    public static void AsignarCuidador() {
        System.out.println("\n*** Asignar Cuidador a Animal ***");

        System.out.println("Seleccione un cuidador:");
        for (int i = 0; i < totalCuidadores; i++) {
            System.out.println("[" + (i + 1) + "] " + cuidadores[i].getNombre() + " - Turno: " + cuidadores[i].getTurno());
        }
        System.out.print("  >. Ingrese numero de cuidador: ");
        int idxC = teclado.nextInt() - 1;

        if (idxC < 0 || idxC >= totalCuidadores) {
            System.out.println(" Cuidador no encontrado.");
            return;
        }

        System.out.println("\nSeleccione un animal:");
        for (int i = 0; i < totalAnimales; i++) {
            System.out.println("[" + (i + 1) + "] " + animales[i].getNombre() + " (" + animales[i].getClass().getSimpleName() + ")");
        }
        System.out.print("  >. Ingrese numero de animal: ");
        int idxA = teclado.nextInt() - 1;

        if (idxA < 0 || idxA >= totalAnimales) {
            System.out.println(" Animal no encontrado.");
            return;
        }

        cuidadores[idxC].alimentar(animales[idxA]);
    }

    public static void Salir() {
        System.out.println("Hasta pronto!");
        System.out.println(":)");
        System.exit(0);
    }

}
