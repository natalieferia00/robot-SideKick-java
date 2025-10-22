import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // La clase SideKick debe estar definida para que esto funcione
        SideKick sideKickObject = new SideKick();
        boolean running = true;

        System.out.println("=========================================");
        System.out.println("  Interfaz de Control de SideKick V2.0 ");
        System.out.println("=========================================");

        // El robot inicia la recarga al encenderse
        sideKickObject.startCharging();

        while (running) {

            System.out.println("\n--- ESTADO ACTUAL ---");
            System.out.println("Nivel de Batería: " + sideKickObject.getBatteryLevel() + "%");
            System.out.println("Modo Actual: " + sideKickObject.getModeOfOperation().getDescription());
            System.out.println("---------------------");

            System.out.println("\nOpciones:");
            // 1. Limpiar Casa
            System.out.println("1. Limpiar (Costo: " + SideKickMode.CLEANING.getBatteryConsumption() + "%)");
            // 2. Cocinar Comida
            System.out.println("2. Cocinar (Costo: " + SideKickMode.COOKING.getBatteryConsumption() + "%)");
            // 3. Cargar
            System.out.println("3. Cargar Batería");
            // 4. Ejecutar (Se usa para confirmar la acción en el modo seleccionado)
            System.out.println("4. Ejecutar Tarea (Activa el modo seleccionado)");
            // 5. Salir
            System.out.println("5. Salir");
            System.out.print("Elige el número de la acción: ");

            try {
                int choice = scanner.nextInt();
                // Limpia el buffer de entrada para evitar problemas de bucle infinito/saltos
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        // Selecciona el modo CLEANING. setModeOfOperation verifica la batería.
                        sideKickObject.setModeOfOperation(SideKickMode.CLEANING);
                        break;
                    case 2:
                        // Selecciona el modo COOKING. setModeOfOperation verifica la batería.
                        sideKickObject.setModeOfOperation(SideKickMode.COOKING);
                        break;
                    case 3:
                        // Inicia el proceso de carga inmediatamente.
                        sideKickObject.startCharging();
                        break;
                    case 4:
                        // Ejecuta la acción del modo actualmente seleccionado.
                        sideKickObject.takeAction();
                        break;
                    case 5:
                        running = false;
                        System.out.println(" SideKick apagado. ¡Hasta pronto!");
                        break;
                    default:
                        System.out.println("Opción no válida. Inténtalo de nuevo.");
                }

            } catch (InputMismatchException e) {
                System.out.println(" Entrada no válida. Por favor, ingresa un número.");
                // Limpia el token no numérico en el buffer
                scanner.next();
            }
        }

        scanner.close();
    }
}