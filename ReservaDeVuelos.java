import java.util.Locale;
import java.util.Scanner;

public class ReservaDeVuelos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);  // Fija el punto como separador decimal para evitar conflictos por configuración regional
        int asientos = 200;
        String repetir = "Si";

        while (asientos > 0 && repetir.equalsIgnoreCase("Si")) {
            System.out.println("\nAsientos disponibles: " + asientos);
            System.out.print("Horas faltantes para el vuelo: ");
            int horas = sc.nextInt();
            sc.nextLine();

            if (!validarTiempo(horas)) {
                System.out.println("Reserva rechazada: tiempo fuera del rango permitido (48 a 720 horas).");
            } else {
                System.out.print("Nombre completo: "); String nombre = sc.nextLine();
                System.out.print("Documento/pasaporte: "); String doc = sc.nextLine();
                System.out.print("Contacto (teléfono/correo): "); String contacto = sc.nextLine();
                System.out.print("Origen: "); String origen = sc.nextLine();
                System.out.print("Destino: "); String destino = sc.nextLine();
                System.out.print("Fecha de vuelo: "); String fecha = sc.nextLine();

                System.out.print("Tipo de boleto (1=Ida, 2=Ida y vuelta, 3=Escala): ");
                int tipo = sc.nextInt();
                sc.nextLine();
                String escala = "";
                if (tipo == 3) {
                    System.out.print("Ciudad de escala: ");
                    escala = sc.nextLine();
                }

                System.out.print("Clase (1=Estándar [1 maleta/hasta 23kg], 2=Preferencial [2 maletas/hasta 30kg]): ");
                int clase = sc.nextInt();
                System.out.print("Cantidad de maletas: "); int maletas = sc.nextInt();
                System.out.print("Peso total (kg): "); double peso = sc.nextDouble();  // Si es decimal, usar el punto como separador (ej: 15.8 kg)
                sc.nextLine();

                if (validarEquipaje(clase, maletas, peso)) {
                    asientos--;
                    String ruta = armarRuta(tipo, origen, destino, escala);
                    System.out.println("\n--- RESERVA CONFIRMADA ---");
                    System.out.println("Pasajero: " + nombre + " | Doc: " + doc + " | Contacto: " + contacto);
                    System.out.println("Fecha: " + fecha + " | Ruta: " + ruta);
                    System.out.println("Asientos restantes: " + asientos);
                } else {
                    System.out.println("Reserva rechazada: equipaje excede los límites de la clase.");
                }
            }

            if (asientos > 0) {
                System.out.print("\n¿Desea otra reserva? (Si/No): ");
                repetir = sc.nextLine();
            }
        }
        System.out.println("Fin del sistema.");
        sc.close();
    }

    public static boolean validarTiempo(int horas) {
        return horas >= 48 && horas <= 720;
    }

    public static String armarRuta(int tipo, String origen, String destino, String escala) {
        switch (tipo) {
            case 2: return origen + " -> " + destino + " -> " + origen;
            case 3: return origen + " -> " + escala + " -> " + destino;
            default: return origen + " -> " + destino;
        }
    }

    public static boolean validarEquipaje(int clase, int maletas, double peso) {
        if (maletas < 0 || peso < 0) return false;
        if (maletas == 0) return (clase == 1 || clase == 2) && peso == 0;
        if (clase == 1) return maletas == 1 && peso <= 23;
        if (clase == 2) return maletas <= 2 && peso <= 30;
        return false;
    }
}
