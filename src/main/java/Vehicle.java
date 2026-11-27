import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Vehicle {
    private final String vin;
    private final String model;
    private final Engine engine; // Composition: owned exclusively by Vehicle
    private final List<MaintenanceLog> maintenanceHistory; // Composition
    private Driver assignedDriver; // Aggregation: optional external driver

    public Vehicle(String vin, String model,
                   String engineNumber, int displacementCC, String fuelType) {
        if (vin == null || vin.isBlank()) {
            throw new IllegalArgumentException("vin must not be null or blank.");
        }
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("model must not be null or blank.");
        }
        this.vin = vin.trim();
        this.model = model.trim();
        // Engine is instantiated inside Vehicle constructor, never passed from outside
        this.engine = new Engine(engineNumber, displacementCC, fuelType);
        this.maintenanceHistory = new ArrayList<>();
    }

    public String getVin() {
        return vin;
    }

    public String getModel() {
        return model;
    }

    public Driver getAssignedDriver() {
        return assignedDriver;
    }

    public void assignDriver(Driver driver) {
        this.assignedDriver = driver;
    }

    public void unassignDriver() {
        this.assignedDriver = null;
    }

    // Defensive copy of Engine to prevent representation exposure
    public Engine getEngine() {
        return new Engine(this.engine);
    }

    public void addMaintenanceRecord(String logId, String description, double cost) {
        MaintenanceLog log = new MaintenanceLog(logId, description, cost);
        this.maintenanceHistory.add(log);
    }

    // Returns an unmodifiable list of defensive clones
    public List<MaintenanceLog> getMaintenanceHistory() {
        List<MaintenanceLog> copies = new ArrayList<>(this.maintenanceHistory.size());
        for (MaintenanceLog log : this.maintenanceHistory) {
            copies.add(new MaintenanceLog(log));
        }
        return Collections.unmodifiableList(copies);
    }

    @Override
    public String toString() {
        return "Vehicle{vin='" + vin + "', model='" + model + "', engine=" + engine
                + ", driver=" + (assignedDriver != null ? assignedDriver.getFullName() : "None")
                + ", logs=" + maintenanceHistory.size() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicle vehicle)) return false;
        return Objects.equals(vin, vehicle.vin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vin);
    }

 
}