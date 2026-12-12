
import java.util.Scanner;

public class ReservaVuelos {

    static Scanner sc = new Scanner(System.in);

    static int asientosDisponibles = 10;

    static final long TIEMPO_LIMITE = 5 * 60 * 1000;
    static long tiempoInicio = System.currentTimeMillis();

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE RESERVA DE VUELOS =====");
            System.out.println("1. Reservar vuelo");
            System.out.println("2. Consultar asientos");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            if (tiempoTerminado()) {
                System.out.println("El tiempo de reserva ha terminado.");
                break;
            }

            switch (opcion) {

                case 1:
                    reservarVuelo();
                    break;

                case 2:
                    consultarAsientos();
                    break;

                case 3:
                    System.out.println("Gracias por utilizar el sistema.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 3);

        sc.close();
    }

    // Metodo para verificar el tiempo
    public static boolean tiempoTerminado() {

        long tiempoActual = System.currentTimeMillis();

        return tiempoActual - tiempoInicio >= TIEMPO_LIMITE;
    }

    // Metodo para reservar un vuelo
    public static void reservarVuelo() {

        if (asientosDisponibles <= 0) {
            System.out.println("No hay asientos disponibles.");
            return;
        }

        System.out.println("\n--- DATOS DEL PASAJERO ---");

        System.out.print("Ingrese el nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese la cedula: ");
        String cedula = sc.nextLine();

        System.out.print("Ingrese la edad: ");
        int edad = sc.nextInt();
        sc.nextLine();

        System.out.println("\nTipo de boleto:");
        System.out.println("1. Nacional");
        System.out.println("2. Internacional");
        System.out.print("Seleccione: ");

        int tipoBoleto = sc.nextInt();
        sc.nextLine();

        String ruta;

        switch (tipoBoleto) {

            case 1:
                System.out.println("Rutas nacionales:");
                System.out.println("1. Quito - Guayaquil");
                System.out.println("2. Guayaquil - Cuenca");
                System.out.print("Seleccione la ruta: ");

                int rutaNacional = sc.nextInt();
                sc.nextLine();

                if (rutaNacional == 1) {
                    ruta = "Quito - Guayaquil";
                } else if (rutaNacional == 2) {
                    ruta = "Guayaquil - Cuenca";
                } else {
                    System.out.println("Ruta no valida.");
                    return;
                }
                break;

            case 2:
                System.out.println("Rutas internacionales:");
                System.out.println("1. Guayaquil - Madrid");
                System.out.println("2. Quito - Miami");
                System.out.print("Seleccione la ruta: ");

                int rutaInternacional = sc.nextInt();
                sc.nextLine();

                if (rutaInternacional == 1) {
                    ruta = "Guayaquil - Madrid";
                } else if (rutaInternacional == 2) {
                    ruta = "Quito - Miami";
                } else {
                    System.out.println("Ruta no valida.");
                    return;
                }
                break;

            default:
                System.out.println("Tipo de boleto no valido.");
                return;
        }

        System.out.print("Cantidad de maletas (maximo 2): ");
        int maletas = sc.nextInt();

        if (maletas < 0 || maletas > 2) {
            System.out.println("Cantidad de maletas no permitida.");
            sc.nextLine();
            return;
        }

        double pesoTotal = 0;

        for (int i = 1; i <= maletas; i++) {

            System.out.print("Peso de la maleta "
                    + i + " en kg: ");

            double peso = sc.nextDouble();

            if (peso <= 0 || peso > 23) {
                System.out.println("Peso no permitido.");
                System.out.println("Maximo 23 kg por maleta.");
                sc.nextLine();
                return;
            }

            pesoTotal = pesoTotal + peso;
        }

        sc.nextLine();

        // Verificar el tiempo antes de confirmar
        if (tiempoTerminado()) {
            System.out.println("El tiempo de reserva ha terminado.");
            return;
        }

        asientosDisponibles--;

        System.out.println("\n===== RESERVA EXITOSA =====");
        System.out.println("Pasajero: " + nombre);
        System.out.println("Cedula: " + cedula);
        System.out.println("Edad: " + edad);
        System.out.println("Tipo de boleto: "
                + (tipoBoleto == 1 ? "Nacional" : "Internacional"));
        System.out.println("Ruta: " + ruta);
        System.out.println("Cantidad de maletas: " + maletas);
        System.out.println("Peso total: " + pesoTotal + " kg");
        System.out.println("Asiento reservado correctamente.");
    }

    // Metodo para consultar los asientos
    public static void consultarAsientos() {

        System.out.println("Asientos disponibles: "
                + asientosDisponibles);
    }
}