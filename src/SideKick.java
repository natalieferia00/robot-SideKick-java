/**
 * Clase SideKick: Robot doméstico con gestión de batería y modos de operación.
 * Utiliza 'enum' para los modos, mejorando la robustez.
 */
class SideKick {
    // Propiedades privadas
    private int batteryLevel = 0;
    private SideKickMode modeOfOperation = SideKickMode.CHARGING; // Ahora usa el enum

    // Constructor
    public SideKick() {
        System.out.println("SideKick encendido. Batería al " + batteryLevel + "%.");
    }

    // --- MÉTODOS GETTER ---

    public int getBatteryLevel() {
        return batteryLevel;
    }

    public SideKickMode getModeOfOperation() {
        return modeOfOperation;
    }

    // --- MÉTODOS SETTER y Lógica de Recarga ---

    private void setBatteryLevel(int level) {
        if (level >= 0 && level <= 100) {
            this.batteryLevel = level;
        }
    }

    /**
     * Simula la recarga. Pone el modo en CHARGING.
     */
    public void startCharging() {
        this.modeOfOperation = SideKickMode.CHARGING;
        System.out.println("\n🔌 SideKick conectado. Iniciando recarga...");

        // Simulación de carga: aumenta la batería al 100%
        for (int i = batteryLevel; i <= 100; i += 10) {
            setBatteryLevel(i);
        }

        this.batteryLevel = 100;
        batteryFullAction();
    }

    /**
     * Setter para el modo. Ahora acepta un objeto SideKickMode.
     */
    public void setModeOfOperation(SideKickMode mode) {
        if (mode != SideKickMode.CHARGING) {
            if (batteryLevel >= mode.getBatteryConsumption()) {
                this.modeOfOperation = mode;
                System.out.println("Modo de operación cambiado a: " + this.modeOfOperation.getDescription());
            } else {
                // Nuevo mensaje de alerta mejorado
                System.out.println("Batería insuficiente para el modo " + mode.getDescription() +
                        ". Requiere " + mode.getBatteryConsumption() + "%. ¡Debes cargar la batería!");
                this.modeOfOperation = SideKickMode.IDLE;
            }
        } else {
            System.out.println("Para cargar, use la opción 'Cargar' en el menú principal (Opción 3).");
        }
    }

    // --- FUNCIONALIDAD INTERNA (Métodos de Acción) ---

    private void batteryFullAction() {
        System.out.println("Batería cargada al 100%. ¡Listo para trabajar!");
        this.modeOfOperation = SideKickMode.IDLE;
    }

    // Nuevos métodos para imprimir la acción de la tarea
    private void executeClean() {
        System.out.println("Robot barriendo, aspirando y puliendo...");
    }

    private void executeCook() {
        System.out.println("Robot midiendo ingredientes y cocinando...");
    }

    // --- MÉTODO PÚBLICO DE ACCIÓN (Interfaz) ---

    /**
     * Ejecuta una tarea basada en el modo actual, imprime el feedback y consume batería.
     */
    public void takeAction() {
        SideKickMode currentMode = getModeOfOperation();
        int consumption = currentMode.getBatteryConsumption();

        if (consumption > 0) {
            // 1. Verificar si la batería es suficiente ANTES de empezar la tarea
            if (batteryLevel < consumption) {
                System.out.println("\n ERROR: Batería insuficiente para iniciar la tarea.");
                System.out.println("Batería: " + batteryLevel + "%. Costo: " + consumption + "%. ¡NECESITAS RECARGAR!");
                this.modeOfOperation = SideKickMode.IDLE;
                return;
            }

            // 2. Ejecutar la acción y dar feedback
            System.out.println("\n--- Ejecutando Tarea: " + currentMode.getDescription() + " ---");
            switch (currentMode) {
                case CLEANING:
                    executeClean(); // Llama a la función que imprime el proceso
                    System.out.println("Tarea completada: La casa está reluciente.");
                    break;
                case COOKING:
                    executeCook(); // Llama a la función que imprime el proceso
                    System.out.println("Tarea completada: ¡Comida servida!");
                    break;
                default:
                    System.out.println("Modo desconocido. Esperando instrucciones.");
            }

            // 3. Consumo de batería y feedback
            batteryLevel -= consumption;
            System.out.println("Consumo de energía: -" + consumption + "%. Batería restante: " + batteryLevel + "%.");

            // 4. Verificar si la batería se agotó después de la acción
            if (batteryLevel <= 0) {
                this.batteryLevel = 0;
                System.out.println("¡BATERÍA AGOTADA! Robot inoperativo. Por favor, selecciona la opción 3 (Cargar).");
                this.modeOfOperation = SideKickMode.CHARGING; // Se queda en modo carga, aunque esté en 0%
            } else {
                this.modeOfOperation = SideKickMode.IDLE; // Vuelve a reposo
            }

        } else if (currentMode == SideKickMode.CHARGING) {
            System.out.println("SideKick está en recarga. No puede realizar tareas.");
        } else {
            System.out.println("SideKick está en modo Reposo. Elige una acción (1 o 2) y luego Ejecutar (4).");
        }
    }
}