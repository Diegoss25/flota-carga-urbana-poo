import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Vehiculo> flota = new ArrayList<>();

        flota.add(new CamionElectrico("E-BOL123", 2500.0, 14500.0, 90.0));
        flota.add(new MotocicletaCarga("M-XYZ89", 150.0, 3200.0, 200));

        System.out.println("=== SISTEMA DE GESTION Y SIMULACION DE FLOTA URBANA ===");
        boolean continuar = true;

        while (continuar) {
            try {
                System.out.print("\nIngrese la distancia del envio en Km: ");
                double distancia = sc.nextDouble();

                System.out.print("Ingrese el peso de la carga en Kg: ");
                double peso = sc.nextDouble();

                if (distancia <= 0 || peso <= 0) {
                    System.out.println("Error: La distancia y el peso deben ser mayores a cero.");
                    continue;
                }

                System.out.println("\n--- RESULTADOS DE COTIZACION Y POLIMORFISMO ---");
                for (Vehiculo v : flota) {
                    System.out.println(v.obtenerFichaTecnica());

                    if (peso > v.getCapacidadCargaKg()) {
                        System.out.println("ESTADO: Excede la capacidad maxima del vehiculo (" + v.getCapacidadCargaKg() + " kg).\n");
                    } else {
                        double costo = v.calcularCostoEnvio(distancia, peso);
                        System.out.println("Costo Estimado de Envio: $" + String.format("%,.2f", costo) + " COP\n");
                    }
                }

                System.out.print("¿Desea realizar otra cotizacion? (s/n): ");
                String opcion = sc.next();
                continuar = opcion.equalsIgnoreCase("s");

            } catch (InputMismatchException e) {
                System.out.println("Error: Ingrese valores numericos validos.");
                sc.nextLine(); // Limpia el buffer del Scanner
            }
        }

        System.out.println("Simulacion finalizada.");
        sc.close();
    }
}