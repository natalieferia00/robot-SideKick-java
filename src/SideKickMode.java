/**
 * Enum SideKickMode: Define los modos de operación válidos para el SideKick.
 * Mucho más seguro y robusto que usar Strings.
 */
public enum SideKickMode {
    CHARGING("Charging", 0),
    CLEANING("Cleaning", 15), // Consumo de 15% por acción
    COOKING("Cooking", 25),  // Consumo de 25% por acción
    IDLE("💤 Idle", 0);

    private final String description;
    private final int batteryConsumption;

    SideKickMode(String description, int consumption) {
        this.description = description;
        this.batteryConsumption = consumption;
    }

    public String getDescription() {
        return description;
    }

    public int getBatteryConsumption() {
        return batteryConsumption;
    }
}